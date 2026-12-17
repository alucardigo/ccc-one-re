package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedTextField.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a»\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\f\u0010\u001e\u001a\u00020\u0004*\u00020\u0004H\u0000¨\u0006\u001f"}, d2 = {"RoundedTextField", "", "textState", "Landroidx/compose/runtime/MutableState;", "", "modifier", "Landroidx/compose/ui/Modifier;", "borderColor", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "", "maxLines", "", "placeHolderText", "paddingLeadingIconEnd", "Landroidx/compose/ui/unit/Dp;", "paddingTrailingIconStart", "leadingIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "trailingIcon", "RoundedTextField-VkzZp88", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/Modifier;JJILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILjava/lang/String;FFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "formatToPhone", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RoundedTextFieldKt {
    static final Unit RoundedTextField_VkzZp88$lambda$1(MutableState mutableState, Modifier modifier, long j, long j2, int i, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z, int i2, String str, float f, float f2, Function2 function2, Function2 function3, int i3, int i4, int i5, Composer composer, int i6) throws IOException {
        m10695RoundedTextFieldVkzZp88(mutableState, modifier, j, j2, i, keyboardOptions, keyboardActions, z, i2, str, f, f2, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0133  */
    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:106:0x0143  */
    /* JADX WARN: Code duplicated, block: B:107:0x014c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:112:0x015d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0162  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0171  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0182  */
    /* JADX WARN: Code duplicated, block: B:125:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0193  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:131:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01be  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:159:0x0203  */
    /* JADX WARN: Code duplicated, block: B:166:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x022f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0238  */
    /* JADX WARN: Code duplicated, block: B:171:0x0247  */
    /* JADX WARN: Code duplicated, block: B:173:0x024b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0253  */
    /* JADX WARN: Code duplicated, block: B:176:0x025a  */
    /* JADX WARN: Code duplicated, block: B:178:0x025d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0266  */
    /* JADX WARN: Code duplicated, block: B:181:0x026d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0271  */
    /* JADX WARN: Code duplicated, block: B:184:0x0273  */
    /* JADX WARN: Code duplicated, block: B:186:0x0277  */
    /* JADX WARN: Code duplicated, block: B:187:0x027b  */
    /* JADX WARN: Code duplicated, block: B:189:0x027f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0282  */
    /* JADX WARN: Code duplicated, block: B:192:0x0286  */
    /* JADX WARN: Code duplicated, block: B:193:0x028b  */
    /* JADX WARN: Code duplicated, block: B:195:0x028f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0294  */
    /* JADX WARN: Code duplicated, block: B:198:0x0298  */
    /* JADX WARN: Code duplicated, block: B:199:0x029b  */
    /* JADX WARN: Code duplicated, block: B:201:0x029f  */
    /* JADX WARN: Code duplicated, block: B:202:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:209:0x036c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0378  */
    /* JADX WARN: Code duplicated, block: B:213:0x037c  */
    /* JADX WARN: Code duplicated, block: B:216:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:220:0x0466  */
    /* JADX WARN: Code duplicated, block: B:223:0x0472  */
    /* JADX WARN: Code duplicated, block: B:224:0x0476  */
    /* JADX WARN: Code duplicated, block: B:227:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:228:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:231:0x0501  */
    /* JADX WARN: Code duplicated, block: B:233:0x0509  */
    /* JADX WARN: Code duplicated, block: B:236:0x057e  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0652  */
    /* JADX WARN: Code duplicated, block: B:251:0x0671  */
    /* JADX WARN: Code duplicated, block: B:252:0x068b  */
    /* JADX WARN: Code duplicated, block: B:255:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:260:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Code duplicated, block: B:96:0x0125  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    /* JADX INFO: renamed from: RoundedTextField-VkzZp88, reason: not valid java name */
    public static final void m10695RoundedTextFieldVkzZp88(final MutableState<String> textState, Modifier modifier, long j, long j2, int i, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z, int i2, String str, float f, float f2, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i3, final int i4, final int i5) throws IOException {
        Modifier modifier2;
        int i6;
        long jM6622getTransparent0d7_KjU;
        int i7;
        int i8;
        final int i9;
        int i10;
        int i11;
        KeyboardOptions keyboardOptions2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        boolean z2;
        final long j3;
        final KeyboardActions keyboardActions2;
        final boolean z3;
        final int i33;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        Composer composer2;
        final Modifier modifier3;
        final long j4;
        final KeyboardOptions keyboardOptions3;
        final String str2;
        final float f3;
        final float f4;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM2990getPrimary0d7_KjU;
        int iM9089getTextPjHm6EE;
        KeyboardActions keyboardActions3;
        boolean z4;
        int i34;
        final String str3;
        float fM9424constructorimpl;
        float fM9424constructorimpl2;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Function2<? super Composer, ? super Integer, Unit> function7;
        KeyboardActions keyboardActions4;
        boolean z5;
        long j5;
        long j6;
        int i35;
        int i36;
        Function0<ComposeUiNode> constructor;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function0<ComposeUiNode> constructor2;
        boolean z6;
        Object objRememberedValue;
        Composer composer3;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i37;
        Intrinsics.checkNotNullParameter(textState, "textState");
        Composer composerStartRestartGroup = composer.startRestartGroup(-921558515);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RoundedTextField)N(textState,modifier,borderColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,keyboardType:c#ui.text.input.KeyboardType,keyboardOptions,keyboardActions,singleLine,maxLines,placeHolderText,paddingLeadingIconEnd:c#ui.unit.Dp,paddingTrailingIconStart:c#ui.unit.Dp,leadingIcon,trailingIcon)40@1685L2332:RoundedTextField.kt#odpykx");
        int i38 = (i3 & 6) == 0 ? (composerStartRestartGroup.changed(textState) ? 4 : 2) | i3 : i3;
        int i39 = i5 & 2;
        if (i39 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i38 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                if ((i5 & 4) == 0 || !composerStartRestartGroup.changed(j)) {
                    i37 = 128;
                } else {
                    i37 = 256;
                }
                i38 |= i37;
            }
            i6 = i5 & 8;
            if (i6 != 0) {
                i38 |= 3072;
                jM6622getTransparent0d7_KjU = j2;
            } else {
                jM6622getTransparent0d7_KjU = j2;
                if ((i3 & 3072) == 0) {
                    if (composerStartRestartGroup.changed(jM6622getTransparent0d7_KjU)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i38 |= i7;
                }
            }
            i8 = i5 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    i9 = i;
                    if (composerStartRestartGroup.changed(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i38 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    i38 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i38 |= i12;
                    }
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i38 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(keyboardActions)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i38 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i38 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i38 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i38 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        if ((i3 & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(str)) {
                                i20 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i20 = 268435456;
                            }
                            i38 |= i20;
                        }
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        i24 = i5 & 2048;
                        if (i24 != 0) {
                            i22 |= 48;
                        } else if ((i4 & 48) != 0) {
                            if (composerStartRestartGroup.changed(f2)) {
                                i25 = 32;
                            } else {
                                i25 = 16;
                            }
                            i22 |= i25;
                        }
                        i26 = i22;
                        i27 = i5 & 4096;
                        if (i27 != 0) {
                            i28 = i26 | 384;
                        } else if ((i4 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i29 = 256;
                            } else {
                                i29 = 128;
                            }
                            i28 = i26 | i29;
                        } else {
                            i28 = i26;
                        }
                        i30 = i5 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                        } else {
                            i31 = i28;
                            if ((i4 & 3072) == 0) {
                                i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                            } else {
                                i32 = i31;
                            }
                        }
                        if ((i38 & 306783379) == 306783378 || (i32 & 1171) != 1170) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                            if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i39 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i5 & 4) != 0) {
                                    jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                    i38 &= -897;
                                } else {
                                    jM2990getPrimary0d7_KjU = j;
                                }
                                if (i6 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                }
                                if (i8 != 0) {
                                    iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                                } else {
                                    iM9089getTextPjHm6EE = i9;
                                }
                                if (i11 != 0) {
                                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                }
                                if (i13 != 0) {
                                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                                } else {
                                    keyboardActions3 = keyboardActions;
                                }
                                if (i15 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if (i17 != 0) {
                                    i34 = Integer.MAX_VALUE;
                                } else {
                                    i34 = i2;
                                }
                                if (i19 != 0) {
                                    str3 = null;
                                } else {
                                    str3 = str;
                                }
                                if (i21 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                                } else {
                                    fM9424constructorimpl = f;
                                }
                                if (i24 != 0) {
                                    fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                                } else {
                                    fM9424constructorimpl2 = f2;
                                }
                                if (i27 != 0) {
                                    function6 = null;
                                } else {
                                    function6 = function2;
                                }
                                if (i30 != 0) {
                                    function7 = null;
                                } else {
                                    function7 = function3;
                                }
                                long j7 = jM6622getTransparent0d7_KjU;
                                keyboardActions4 = keyboardActions3;
                                z5 = z4;
                                j5 = j7;
                                j6 = jM2990getPrimary0d7_KjU;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i5 & 4) != 0) {
                                    i38 &= -897;
                                }
                                i34 = i2;
                                fM9424constructorimpl = f;
                                fM9424constructorimpl2 = f2;
                                function6 = function2;
                                function7 = function3;
                                i38 = i38;
                                iM9089getTextPjHm6EE = i9;
                                modifier2 = modifier2;
                                j5 = jM6622getTransparent0d7_KjU;
                                keyboardOptions2 = keyboardOptions2;
                                j6 = j;
                                keyboardActions4 = keyboardActions;
                                z5 = z;
                                str3 = str;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                            }
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            i35 = i38;
                            i36 = i32;
                            Modifier modifierClip = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            Modifier modifier4 = modifier2;
                            long j8 = j6;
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                            function8 = function6;
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(1587111508);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                                function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1587147065);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            float f5 = fM9424constructorimpl;
                            float f6 = fM9424constructorimpl2;
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), f5, 0.0f, f6, 0.0f, 10, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                            String value = textState.getValue();
                            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(boxScopeInstance.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                            if ((i35 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z6 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String str4 = str3;
                            long j9 = j5;
                            KeyboardActions keyboardActions5 = keyboardActions4;
                            boolean z7 = z5;
                            int i40 = i34;
                            KeyboardOptions keyboardOptions4 = keyboardOptions2;
                            BasicTextFieldKt.BasicTextField(value, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs, false, false, (TextStyle) null, keyboardOptions4, keyboardActions5, z7, i40, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                            composer3 = composerStartRestartGroup;
                            if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE()) && textState.getValue().length() > 0) {
                                composer3.startReplaceGroup(505812578);
                                ComposerKt.sourceInformation(composer3, "91@3620L293");
                                String value2 = textState.getValue();
                                StringBuilder sb = new StringBuilder();
                                int length = value2.length();
                                for (int i41 = 0; i41 < length; i41++) {
                                    char cCharAt = value2.charAt(i41);
                                    if (Character.isDigit(cCharAt)) {
                                        sb.append(cCharAt);
                                    }
                                }
                                textState.setValue(sb.toString());
                                if (textState.getValue().length() > 10) {
                                    String strSubstring = textState.getValue().substring(0, 10);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    textState.setValue(strSubstring);
                                }
                                TextKt.m3238Text4IGK_g(formatToPhone(textState.getValue()), boxScopeInstance.align(BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(19.0f), 0.0f, 2, null), ColorKt.Color(4294638330L), null, 2, null), Alignment.INSTANCE.getCenterStart()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131068);
                                composer3 = composer3;
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(506332479);
                                composer3.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            function9 = function7;
                            if (function9 != null) {
                                composer3.startReplaceGroup(1589091571);
                                ComposerKt.sourceInformation(composer3, "102@3987L14");
                                function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(1589128089);
                                composer3.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function5 = function8;
                            f3 = f5;
                            i9 = iM9089getTextPjHm6EE;
                            composer2 = composer3;
                            function4 = function9;
                            modifier3 = modifier4;
                            f4 = f6;
                            j3 = j8;
                            str2 = str4;
                            j4 = j9;
                            keyboardOptions3 = keyboardOptions4;
                            keyboardActions2 = keyboardActions5;
                            z3 = z7;
                            i33 = i40;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            j3 = j;
                            keyboardActions2 = keyboardActions;
                            z3 = z;
                            i33 = i2;
                            function4 = function3;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            j4 = jM6622getTransparent0d7_KjU;
                            keyboardOptions3 = keyboardOptions2;
                            str2 = str;
                            f3 = f;
                            f4 = f2;
                            function5 = function2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i38 |= 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    i24 = i5 & 2048;
                    if (i24 != 0) {
                        i22 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i22 |= i25;
                    }
                    i26 = i22;
                    i27 = i5 & 4096;
                    if (i27 != 0) {
                        i28 = i26 | 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i28 = i26 | i29;
                    } else {
                        i28 = i26;
                    }
                    i30 = i5 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                    } else {
                        i31 = i28;
                        if ((i4 & 3072) == 0) {
                            i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                        } else {
                            i32 = i31;
                        }
                    }
                    if ((i38 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                        if ((i3 & 1) != 0) {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j10 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j10;
                            j6 = jM2990getPrimary0d7_KjU;
                        } else {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j11 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j11;
                            j6 = jM2990getPrimary0d7_KjU;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                        }
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        i35 = i38;
                        i36 = i32;
                        Modifier modifierClip2 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier5 = modifier2;
                        long j12 = j6;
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
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                        function8 = function6;
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(1587111508);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                            function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1587147065);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        float f7 = fM9424constructorimpl;
                        float f8 = fM9424constructorimpl2;
                        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), f7, 0.0f, f8, 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                        String value3 = textState.getValue();
                        Modifier modifierM2044padding3ABfNKs2 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance2.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                        if ((i35 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z6) {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String str5 = str3;
                        long j13 = j5;
                        KeyboardActions keyboardActions6 = keyboardActions4;
                        boolean z8 = z5;
                        int i42 = i34;
                        KeyboardOptions keyboardOptions5 = keyboardOptions2;
                        BasicTextFieldKt.BasicTextField(value3, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs2, false, false, (TextStyle) null, keyboardOptions5, keyboardActions6, z8, i42, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                        composer3 = composerStartRestartGroup;
                        if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        function9 = function7;
                        if (function9 != null) {
                            composer3.startReplaceGroup(1589091571);
                            ComposerKt.sourceInformation(composer3, "102@3987L14");
                            function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(1589128089);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function8;
                        f3 = f7;
                        i9 = iM9089getTextPjHm6EE;
                        composer2 = composer3;
                        function4 = function9;
                        modifier3 = modifier5;
                        f4 = f8;
                        j3 = j12;
                        str2 = str5;
                        j4 = j13;
                        keyboardOptions3 = keyboardOptions5;
                        keyboardActions2 = keyboardActions6;
                        z3 = z8;
                        i33 = i42;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        j3 = j;
                        keyboardActions2 = keyboardActions;
                        z3 = z;
                        i33 = i2;
                        function4 = function3;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        j4 = jM6622getTransparent0d7_KjU;
                        keyboardOptions3 = keyboardOptions2;
                        str2 = str;
                        f3 = f;
                        f4 = f2;
                        function5 = function2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i38 |= 100663296;
                i19 = i5 & 512;
                if (i19 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i20 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i20 = 268435456;
                        }
                        i38 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    i24 = i5 & 2048;
                    if (i24 != 0) {
                        i22 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i22 |= i25;
                    }
                    i26 = i22;
                    i27 = i5 & 4096;
                    if (i27 != 0) {
                        i28 = i26 | 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i28 = i26 | i29;
                    } else {
                        i28 = i26;
                    }
                    i30 = i5 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                    } else {
                        i31 = i28;
                        if ((i4 & 3072) == 0) {
                            i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                        } else {
                            i32 = i31;
                        }
                    }
                    if ((i38 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                        if ((i3 & 1) != 0) {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j14 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j14;
                            j6 = jM2990getPrimary0d7_KjU;
                        } else {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j15 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j15;
                            j6 = jM2990getPrimary0d7_KjU;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                        }
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        i35 = i38;
                        i36 = i32;
                        Modifier modifierClip3 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier6 = modifier2;
                        long j16 = j6;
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
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                        function8 = function6;
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(1587111508);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                            function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1587147065);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        float f9 = fM9424constructorimpl;
                        float f10 = fM9424constructorimpl2;
                        Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), f9, 0.0f, f10, 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default3);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                        String value4 = textState.getValue();
                        Modifier modifierM2044padding3ABfNKs3 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance3.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                        if ((i35 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z6) {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String str6 = str3;
                        long j17 = j5;
                        KeyboardActions keyboardActions7 = keyboardActions4;
                        boolean z9 = z5;
                        int i43 = i34;
                        KeyboardOptions keyboardOptions6 = keyboardOptions2;
                        BasicTextFieldKt.BasicTextField(value4, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs3, false, false, (TextStyle) null, keyboardOptions6, keyboardActions7, z9, i43, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                        composer3 = composerStartRestartGroup;
                        if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        function9 = function7;
                        if (function9 != null) {
                            composer3.startReplaceGroup(1589091571);
                            ComposerKt.sourceInformation(composer3, "102@3987L14");
                            function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(1589128089);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function8;
                        f3 = f9;
                        i9 = iM9089getTextPjHm6EE;
                        composer2 = composer3;
                        function4 = function9;
                        modifier3 = modifier6;
                        f4 = f10;
                        j3 = j16;
                        str2 = str6;
                        j4 = j17;
                        keyboardOptions3 = keyboardOptions6;
                        keyboardActions2 = keyboardActions7;
                        z3 = z9;
                        i33 = i43;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        j3 = j;
                        keyboardActions2 = keyboardActions;
                        z3 = z;
                        i33 = i2;
                        function4 = function3;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        j4 = jM6622getTransparent0d7_KjU;
                        keyboardOptions3 = keyboardOptions2;
                        str2 = str;
                        f3 = f;
                        f4 = f2;
                        function5 = function2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i38 |= 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j18 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j18;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j19 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j19;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip4 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier7 = modifier2;
                    long j110 = j6;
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
                    Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f11 = fM9424constructorimpl;
                    float f12 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), f11, 0.0f, f12, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value5 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs4 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance4.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str7 = str3;
                    long j111 = j5;
                    KeyboardActions keyboardActions8 = keyboardActions4;
                    boolean z10 = z5;
                    int i44 = i34;
                    KeyboardOptions keyboardOptions7 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value5, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs4, false, false, (TextStyle) null, keyboardOptions7, keyboardActions8, z10, i44, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f11;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier7;
                    f4 = f12;
                    j3 = j110;
                    str2 = str7;
                    j4 = j111;
                    keyboardOptions3 = keyboardOptions7;
                    keyboardActions2 = keyboardActions8;
                    z3 = z10;
                    i33 = i44;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 24576;
            i9 = i;
            i11 = i5 & 32;
            if (i11 != 0) {
                i38 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i38 |= i12;
                }
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i38 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(keyboardActions)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i38 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i38 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i38 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i38 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i20 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i20 = 268435456;
                        }
                        i38 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    i24 = i5 & 2048;
                    if (i24 != 0) {
                        i22 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i22 |= i25;
                    }
                    i26 = i22;
                    i27 = i5 & 4096;
                    if (i27 != 0) {
                        i28 = i26 | 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i28 = i26 | i29;
                    } else {
                        i28 = i26;
                    }
                    i30 = i5 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                    } else {
                        i31 = i28;
                        if ((i4 & 3072) == 0) {
                            i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                        } else {
                            i32 = i31;
                        }
                    }
                    if ((i38 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                        if ((i3 & 1) != 0) {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j112 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j112;
                            j6 = jM2990getPrimary0d7_KjU;
                        } else {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j113 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j113;
                            j6 = jM2990getPrimary0d7_KjU;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                        }
                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                        i35 = i38;
                        i36 = i32;
                        Modifier modifierClip5 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier8 = modifier2;
                        long j114 = j6;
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
                        Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                        function8 = function6;
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(1587111508);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                            function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1587147065);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        float f13 = fM9424constructorimpl;
                        float f14 = fM9424constructorimpl2;
                        Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), f13, 0.0f, f14, 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                        String value6 = textState.getValue();
                        Modifier modifierM2044padding3ABfNKs5 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance5.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                        if ((i35 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z6) {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String str8 = str3;
                        long j115 = j5;
                        KeyboardActions keyboardActions9 = keyboardActions4;
                        boolean z11 = z5;
                        int i45 = i34;
                        KeyboardOptions keyboardOptions8 = keyboardOptions2;
                        BasicTextFieldKt.BasicTextField(value6, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs5, false, false, (TextStyle) null, keyboardOptions8, keyboardActions9, z11, i45, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                        composer3 = composerStartRestartGroup;
                        if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        function9 = function7;
                        if (function9 != null) {
                            composer3.startReplaceGroup(1589091571);
                            ComposerKt.sourceInformation(composer3, "102@3987L14");
                            function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(1589128089);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function8;
                        f3 = f13;
                        i9 = iM9089getTextPjHm6EE;
                        composer2 = composer3;
                        function4 = function9;
                        modifier3 = modifier8;
                        f4 = f14;
                        j3 = j114;
                        str2 = str8;
                        j4 = j115;
                        keyboardOptions3 = keyboardOptions8;
                        keyboardActions2 = keyboardActions9;
                        z3 = z11;
                        i33 = i45;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        j3 = j;
                        keyboardActions2 = keyboardActions;
                        z3 = z;
                        i33 = i2;
                        function4 = function3;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        j4 = jM6622getTransparent0d7_KjU;
                        keyboardOptions3 = keyboardOptions2;
                        str2 = str;
                        f3 = f;
                        f4 = f2;
                        function5 = function2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i38 |= 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j116 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j116;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j117 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j117;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip6 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier9 = modifier2;
                    long j118 = j6;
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
                    Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f15 = fM9424constructorimpl;
                    float f16 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default6 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), f15, 0.0f, f16, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default6);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value7 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs6 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance6.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str9 = str3;
                    long j119 = j5;
                    KeyboardActions keyboardActions10 = keyboardActions4;
                    boolean z12 = z5;
                    int i46 = i34;
                    KeyboardOptions keyboardOptions9 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value7, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs6, false, false, (TextStyle) null, keyboardOptions9, keyboardActions10, z12, i46, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f15;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier9;
                    f4 = f16;
                    j3 = j118;
                    str2 = str9;
                    j4 = j119;
                    keyboardOptions3 = keyboardOptions9;
                    keyboardActions2 = keyboardActions10;
                    z3 = z12;
                    i33 = i46;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 100663296;
            i19 = i5 & 512;
            if (i19 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i20 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i20 = 268435456;
                    }
                    i38 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j1110 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j1110;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j1111 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j1111;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip7 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier10 = modifier2;
                    long j1112 = j6;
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
                    Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f17 = fM9424constructorimpl;
                    float f18 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default7 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), f17, 0.0f, f18, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default7);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value8 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs7 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance7.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str10 = str3;
                    long j1113 = j5;
                    KeyboardActions keyboardActions11 = keyboardActions4;
                    boolean z13 = z5;
                    int i47 = i34;
                    KeyboardOptions keyboardOptions10 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value8, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs7, false, false, (TextStyle) null, keyboardOptions10, keyboardActions11, z13, i47, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f17;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier10;
                    f4 = f18;
                    j3 = j1112;
                    str2 = str10;
                    j4 = j1113;
                    keyboardOptions3 = keyboardOptions10;
                    keyboardActions2 = keyboardActions11;
                    z3 = z13;
                    i33 = i47;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & 2048;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                i28 = i26 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i28 = i26 | i29;
            } else {
                i28 = i26;
            }
            i30 = i5 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
            } else {
                i31 = i28;
                if ((i4 & 3072) == 0) {
                    i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                } else {
                    i32 = i31;
                }
            }
            if ((i38 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                if ((i3 & 1) != 0) {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j1114 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j1114;
                    j6 = jM2990getPrimary0d7_KjU;
                } else {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j1115 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j1115;
                    j6 = jM2990getPrimary0d7_KjU;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                }
                Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                i35 = i38;
                i36 = i32;
                Modifier modifierClip8 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier11 = modifier2;
                long j1116 = j6;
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
                Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                function8 = function6;
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(1587111508);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                    function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1587147065);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f19 = fM9424constructorimpl;
                float f110 = fM9424constructorimpl2;
                Modifier modifierM2048paddingqDBjuR0$default8 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), f19, 0.0f, f110, 0.0f, 10, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                String value9 = textState.getValue();
                Modifier modifierM2044padding3ABfNKs8 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance8.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                if ((i35 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String str11 = str3;
                long j1117 = j5;
                KeyboardActions keyboardActions12 = keyboardActions4;
                boolean z14 = z5;
                int i48 = i34;
                KeyboardOptions keyboardOptions11 = keyboardOptions2;
                BasicTextFieldKt.BasicTextField(value9, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs8, false, false, (TextStyle) null, keyboardOptions11, keyboardActions12, z14, i48, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                composer3 = composerStartRestartGroup;
                if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                function9 = function7;
                if (function9 != null) {
                    composer3.startReplaceGroup(1589091571);
                    ComposerKt.sourceInformation(composer3, "102@3987L14");
                    function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(1589128089);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function8;
                f3 = f19;
                i9 = iM9089getTextPjHm6EE;
                composer2 = composer3;
                function4 = function9;
                modifier3 = modifier11;
                f4 = f110;
                j3 = j1116;
                str2 = str11;
                j4 = j1117;
                keyboardOptions3 = keyboardOptions11;
                keyboardActions2 = keyboardActions12;
                z3 = z14;
                i33 = i48;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                j3 = j;
                keyboardActions2 = keyboardActions;
                z3 = z;
                i33 = i2;
                function4 = function3;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                j4 = jM6622getTransparent0d7_KjU;
                keyboardOptions3 = keyboardOptions2;
                str2 = str;
                f3 = f;
                f4 = f2;
                function5 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i38 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) != 0) {
            if ((i5 & 4) == 0) {
                i37 = 128;
            } else {
                i37 = 128;
            }
            i38 |= i37;
        }
        i6 = i5 & 8;
        if (i6 != 0) {
            i38 |= 3072;
            jM6622getTransparent0d7_KjU = j2;
        } else {
            jM6622getTransparent0d7_KjU = j2;
            if ((i3 & 3072) == 0) {
                if (composerStartRestartGroup.changed(jM6622getTransparent0d7_KjU)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i38 |= i7;
            }
        }
        i8 = i5 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                i9 = i;
                if (composerStartRestartGroup.changed(i9)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i38 |= i10;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                i38 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i38 |= i12;
                }
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i38 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(keyboardActions)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i38 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i38 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i38 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i38 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i20 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i20 = 268435456;
                        }
                        i38 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    i24 = i5 & 2048;
                    if (i24 != 0) {
                        i22 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i22 |= i25;
                    }
                    i26 = i22;
                    i27 = i5 & 4096;
                    if (i27 != 0) {
                        i28 = i26 | 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i28 = i26 | i29;
                    } else {
                        i28 = i26;
                    }
                    i30 = i5 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                    } else {
                        i31 = i28;
                        if ((i4 & 3072) == 0) {
                            i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                        } else {
                            i32 = i31;
                        }
                    }
                    if ((i38 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                        if ((i3 & 1) != 0) {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j1118 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j1118;
                            j6 = jM2990getPrimary0d7_KjU;
                        } else {
                            if (i39 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i5 & 4) != 0) {
                                jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                                i38 &= -897;
                            } else {
                                jM2990getPrimary0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            }
                            if (i8 != 0) {
                                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                            } else {
                                iM9089getTextPjHm6EE = i9;
                            }
                            if (i11 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions3 = keyboardActions;
                            }
                            if (i15 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i17 != 0) {
                                i34 = Integer.MAX_VALUE;
                            } else {
                                i34 = i2;
                            }
                            if (i19 != 0) {
                                str3 = null;
                            } else {
                                str3 = str;
                            }
                            if (i21 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i24 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i27 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            if (i30 != 0) {
                                function7 = null;
                            } else {
                                function7 = function3;
                            }
                            long j1119 = jM6622getTransparent0d7_KjU;
                            keyboardActions4 = keyboardActions3;
                            z5 = z4;
                            j5 = j1119;
                            j6 = jM2990getPrimary0d7_KjU;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                        }
                        Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                        i35 = i38;
                        i36 = i32;
                        Modifier modifierClip9 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically9, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier12 = modifier2;
                        long j11110 = j6;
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
                        Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                        function8 = function6;
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(1587111508);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                            function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1587147065);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        float f111 = fM9424constructorimpl;
                        float f112 = fM9424constructorimpl2;
                        Modifier modifierM2048paddingqDBjuR0$default9 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance9, Modifier.INSTANCE, 1.0f, false, 2, null), f111, 0.0f, f112, 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default9);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl18 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                        String value10 = textState.getValue();
                        Modifier modifierM2044padding3ABfNKs9 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance9.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                        if ((i35 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z6) {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String str12 = str3;
                        long j11111 = j5;
                        KeyboardActions keyboardActions13 = keyboardActions4;
                        boolean z15 = z5;
                        int i49 = i34;
                        KeyboardOptions keyboardOptions12 = keyboardOptions2;
                        BasicTextFieldKt.BasicTextField(value10, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs9, false, false, (TextStyle) null, keyboardOptions12, keyboardActions13, z15, i49, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                        composer3 = composerStartRestartGroup;
                        if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(506332479);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        function9 = function7;
                        if (function9 != null) {
                            composer3.startReplaceGroup(1589091571);
                            ComposerKt.sourceInformation(composer3, "102@3987L14");
                            function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(1589128089);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = function8;
                        f3 = f111;
                        i9 = iM9089getTextPjHm6EE;
                        composer2 = composer3;
                        function4 = function9;
                        modifier3 = modifier12;
                        f4 = f112;
                        j3 = j11110;
                        str2 = str12;
                        j4 = j11111;
                        keyboardOptions3 = keyboardOptions12;
                        keyboardActions2 = keyboardActions13;
                        z3 = z15;
                        i33 = i49;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        j3 = j;
                        keyboardActions2 = keyboardActions;
                        z3 = z;
                        i33 = i2;
                        function4 = function3;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        j4 = jM6622getTransparent0d7_KjU;
                        keyboardOptions3 = keyboardOptions2;
                        str2 = str;
                        f3 = f;
                        f4 = f2;
                        function5 = function2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i38 |= 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j11112 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j11112;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j11113 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j11113;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip10 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically10, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier13 = modifier2;
                    long j11114 = j6;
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
                    Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f113 = fM9424constructorimpl;
                    float f114 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default10 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance10, Modifier.INSTANCE, 1.0f, false, 2, null), f113, 0.0f, f114, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl110, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value11 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs10 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance10.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str13 = str3;
                    long j11115 = j5;
                    KeyboardActions keyboardActions14 = keyboardActions4;
                    boolean z16 = z5;
                    int i410 = i34;
                    KeyboardOptions keyboardOptions13 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value11, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs10, false, false, (TextStyle) null, keyboardOptions13, keyboardActions14, z16, i410, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f113;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier13;
                    f4 = f114;
                    j3 = j11114;
                    str2 = str13;
                    j4 = j11115;
                    keyboardOptions3 = keyboardOptions13;
                    keyboardActions2 = keyboardActions14;
                    z3 = z16;
                    i33 = i410;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 100663296;
            i19 = i5 & 512;
            if (i19 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i20 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i20 = 268435456;
                    }
                    i38 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j11116 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j11116;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j11117 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j11117;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip11 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier14 = modifier2;
                    long j11118 = j6;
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
                    Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f115 = fM9424constructorimpl;
                    float f116 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default11 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance11, Modifier.INSTANCE, 1.0f, false, 2, null), f115, 0.0f, f116, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default11);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl112, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value12 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs11 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance11.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str14 = str3;
                    long j11119 = j5;
                    KeyboardActions keyboardActions15 = keyboardActions4;
                    boolean z17 = z5;
                    int i411 = i34;
                    KeyboardOptions keyboardOptions14 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value12, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs11, false, false, (TextStyle) null, keyboardOptions14, keyboardActions15, z17, i411, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f115;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier14;
                    f4 = f116;
                    j3 = j11118;
                    str2 = str14;
                    j4 = j11119;
                    keyboardOptions3 = keyboardOptions14;
                    keyboardActions2 = keyboardActions15;
                    z3 = z17;
                    i33 = i411;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & 2048;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                i28 = i26 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i28 = i26 | i29;
            } else {
                i28 = i26;
            }
            i30 = i5 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
            } else {
                i31 = i28;
                if ((i4 & 3072) == 0) {
                    i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                } else {
                    i32 = i31;
                }
            }
            if ((i38 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                if ((i3 & 1) != 0) {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j111110 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j111110;
                    j6 = jM2990getPrimary0d7_KjU;
                } else {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j111111 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j111111;
                    j6 = jM2990getPrimary0d7_KjU;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                }
                Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                i35 = i38;
                i36 = i32;
                Modifier modifierClip12 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically12, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier15 = modifier2;
                long j111112 = j6;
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
                Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                function8 = function6;
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(1587111508);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                    function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1587147065);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f117 = fM9424constructorimpl;
                float f118 = fM9424constructorimpl2;
                Modifier modifierM2048paddingqDBjuR0$default12 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance12, Modifier.INSTANCE, 1.0f, false, 2, null), f117, 0.0f, f118, 0.0f, 10, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default12);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl114, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                String value13 = textState.getValue();
                Modifier modifierM2044padding3ABfNKs12 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance12.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                if ((i35 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String str15 = str3;
                long j111113 = j5;
                KeyboardActions keyboardActions16 = keyboardActions4;
                boolean z18 = z5;
                int i412 = i34;
                KeyboardOptions keyboardOptions15 = keyboardOptions2;
                BasicTextFieldKt.BasicTextField(value13, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs12, false, false, (TextStyle) null, keyboardOptions15, keyboardActions16, z18, i412, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                composer3 = composerStartRestartGroup;
                if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                function9 = function7;
                if (function9 != null) {
                    composer3.startReplaceGroup(1589091571);
                    ComposerKt.sourceInformation(composer3, "102@3987L14");
                    function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(1589128089);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function8;
                f3 = f117;
                i9 = iM9089getTextPjHm6EE;
                composer2 = composer3;
                function4 = function9;
                modifier3 = modifier15;
                f4 = f118;
                j3 = j111112;
                str2 = str15;
                j4 = j111113;
                keyboardOptions3 = keyboardOptions15;
                keyboardActions2 = keyboardActions16;
                z3 = z18;
                i33 = i412;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                j3 = j;
                keyboardActions2 = keyboardActions;
                z3 = z;
                i33 = i2;
                function4 = function3;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                j4 = jM6622getTransparent0d7_KjU;
                keyboardOptions3 = keyboardOptions2;
                str2 = str;
                f3 = f;
                f4 = f2;
                function5 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i38 |= 24576;
        i9 = i;
        i11 = i5 & 32;
        if (i11 != 0) {
            i38 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            keyboardOptions2 = keyboardOptions;
        } else {
            keyboardOptions2 = keyboardOptions;
            if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(keyboardOptions2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i38 |= i12;
            }
        }
        i13 = i5 & 64;
        if (i13 != 0) {
            i38 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(keyboardActions)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i38 |= i14;
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i38 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i38 |= i16;
        }
        i17 = i5 & 256;
        if (i17 != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(i2)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i38 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i20 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i20 = 268435456;
                    }
                    i38 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & 2048;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    i28 = i26 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i28 = i26 | i29;
                } else {
                    i28 = i26;
                }
                i30 = i5 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                } else {
                    i31 = i28;
                    if ((i4 & 3072) == 0) {
                        i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                    } else {
                        i32 = i31;
                    }
                }
                if ((i38 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                    if ((i3 & 1) != 0) {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j111114 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j111114;
                        j6 = jM2990getPrimary0d7_KjU;
                    } else {
                        if (i39 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                            i38 &= -897;
                        } else {
                            jM2990getPrimary0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        }
                        if (i8 != 0) {
                            iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                        } else {
                            iM9089getTextPjHm6EE = i9;
                        }
                        if (i11 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i15 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i17 != 0) {
                            i34 = Integer.MAX_VALUE;
                        } else {
                            i34 = i2;
                        }
                        if (i19 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i21 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i24 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i27 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i30 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        long j111115 = jM6622getTransparent0d7_KjU;
                        keyboardActions4 = keyboardActions3;
                        z5 = z4;
                        j5 = j111115;
                        j6 = jM2990getPrimary0d7_KjU;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                    }
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    i35 = i38;
                    i36 = i32;
                    Modifier modifierClip13 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically13, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier16 = modifier2;
                    long j111116 = j6;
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
                    Composer composerM5689constructorimpl115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl115, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl115, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl115, Integer.valueOf(iHashCode115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl115, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                    function8 = function6;
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(1587111508);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                        function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1587147065);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f119 = fM9424constructorimpl;
                    float f1110 = fM9424constructorimpl2;
                    Modifier modifierM2048paddingqDBjuR0$default13 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance13, Modifier.INSTANCE, 1.0f, false, 2, null), f119, 0.0f, f1110, 0.0f, 10, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default13);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl116, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl116, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl116, Integer.valueOf(iHashCode116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl116, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                    String value14 = textState.getValue();
                    Modifier modifierM2044padding3ABfNKs13 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance13.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                    if ((i35 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z6) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String str16 = str3;
                    long j111117 = j5;
                    KeyboardActions keyboardActions17 = keyboardActions4;
                    boolean z19 = z5;
                    int i413 = i34;
                    KeyboardOptions keyboardOptions16 = keyboardOptions2;
                    BasicTextFieldKt.BasicTextField(value14, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs13, false, false, (TextStyle) null, keyboardOptions16, keyboardActions17, z19, i413, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                    composer3 = composerStartRestartGroup;
                    if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506332479);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    function9 = function7;
                    if (function9 != null) {
                        composer3.startReplaceGroup(1589091571);
                        ComposerKt.sourceInformation(composer3, "102@3987L14");
                        function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1589128089);
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function8;
                    f3 = f119;
                    i9 = iM9089getTextPjHm6EE;
                    composer2 = composer3;
                    function4 = function9;
                    modifier3 = modifier16;
                    f4 = f1110;
                    j3 = j111116;
                    str2 = str16;
                    j4 = j111117;
                    keyboardOptions3 = keyboardOptions16;
                    keyboardActions2 = keyboardActions17;
                    z3 = z19;
                    i33 = i413;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j3 = j;
                    keyboardActions2 = keyboardActions;
                    z3 = z;
                    i33 = i2;
                    function4 = function3;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    j4 = jM6622getTransparent0d7_KjU;
                    keyboardOptions3 = keyboardOptions2;
                    str2 = str;
                    f3 = f;
                    f4 = f2;
                    function5 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i38 |= 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & 2048;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                i28 = i26 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i28 = i26 | i29;
            } else {
                i28 = i26;
            }
            i30 = i5 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
            } else {
                i31 = i28;
                if ((i4 & 3072) == 0) {
                    i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                } else {
                    i32 = i31;
                }
            }
            if ((i38 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                if ((i3 & 1) != 0) {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j111118 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j111118;
                    j6 = jM2990getPrimary0d7_KjU;
                } else {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j111119 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j111119;
                    j6 = jM2990getPrimary0d7_KjU;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                }
                Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                i35 = i38;
                i36 = i32;
                Modifier modifierClip14 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically14, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier17 = modifier2;
                long j1111110 = j6;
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
                Composer composerM5689constructorimpl117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl117, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl117, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl117, Integer.valueOf(iHashCode117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl117, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                function8 = function6;
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(1587111508);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                    function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1587147065);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f1111 = fM9424constructorimpl;
                float f1112 = fM9424constructorimpl2;
                Modifier modifierM2048paddingqDBjuR0$default14 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance14, Modifier.INSTANCE, 1.0f, false, 2, null), f1111, 0.0f, f1112, 0.0f, 10, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default14);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl118, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl118, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl118, Integer.valueOf(iHashCode118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl118, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                String value15 = textState.getValue();
                Modifier modifierM2044padding3ABfNKs14 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance14.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                if ((i35 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String str17 = str3;
                long j1111111 = j5;
                KeyboardActions keyboardActions18 = keyboardActions4;
                boolean z110 = z5;
                int i414 = i34;
                KeyboardOptions keyboardOptions17 = keyboardOptions2;
                BasicTextFieldKt.BasicTextField(value15, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs14, false, false, (TextStyle) null, keyboardOptions17, keyboardActions18, z110, i414, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                composer3 = composerStartRestartGroup;
                if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                function9 = function7;
                if (function9 != null) {
                    composer3.startReplaceGroup(1589091571);
                    ComposerKt.sourceInformation(composer3, "102@3987L14");
                    function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(1589128089);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function8;
                f3 = f1111;
                i9 = iM9089getTextPjHm6EE;
                composer2 = composer3;
                function4 = function9;
                modifier3 = modifier17;
                f4 = f1112;
                j3 = j1111110;
                str2 = str17;
                j4 = j1111111;
                keyboardOptions3 = keyboardOptions17;
                keyboardActions2 = keyboardActions18;
                z3 = z110;
                i33 = i414;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                j3 = j;
                keyboardActions2 = keyboardActions;
                z3 = z;
                i33 = i2;
                function4 = function3;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                j4 = jM6622getTransparent0d7_KjU;
                keyboardOptions3 = keyboardOptions2;
                str2 = str;
                f3 = f;
                f4 = f2;
                function5 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i38 |= 100663296;
        i19 = i5 & 512;
        if (i19 != 0) {
            if ((i3 & 805306368) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i20 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i20 = 268435456;
                }
                i38 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & 2048;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                i28 = i26 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i28 = i26 | i29;
            } else {
                i28 = i26;
            }
            i30 = i5 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
            } else {
                i31 = i28;
                if ((i4 & 3072) == 0) {
                    i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
                } else {
                    i32 = i31;
                }
            }
            if ((i38 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
                if ((i3 & 1) != 0) {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j1111112 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j1111112;
                    j6 = jM2990getPrimary0d7_KjU;
                } else {
                    if (i39 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                        i38 &= -897;
                    } else {
                        jM2990getPrimary0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    }
                    if (i8 != 0) {
                        iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                    } else {
                        iM9089getTextPjHm6EE = i9;
                    }
                    if (i11 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i15 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i17 != 0) {
                        i34 = Integer.MAX_VALUE;
                    } else {
                        i34 = i2;
                    }
                    if (i19 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i21 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i24 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i27 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i30 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    long j1111113 = jM6622getTransparent0d7_KjU;
                    keyboardActions4 = keyboardActions3;
                    z5 = z4;
                    j5 = j1111113;
                    j6 = jM2990getPrimary0d7_KjU;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
                }
                Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                i35 = i38;
                i36 = i32;
                Modifier modifierClip15 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically15, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip15);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier18 = modifier2;
                long j1111114 = j6;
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
                Composer composerM5689constructorimpl119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl119, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl119, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl119, Integer.valueOf(iHashCode119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl119, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
                function8 = function6;
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(1587111508);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                    function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1587147065);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f1113 = fM9424constructorimpl;
                float f1114 = fM9424constructorimpl2;
                Modifier modifierM2048paddingqDBjuR0$default15 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance15, Modifier.INSTANCE, 1.0f, false, 2, null), f1113, 0.0f, f1114, 0.0f, 10, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default15);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl1110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1110, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1110, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1110, Integer.valueOf(iHashCode1110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1110, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
                String value16 = textState.getValue();
                Modifier modifierM2044padding3ABfNKs15 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance15.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
                if ((i35 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String str18 = str3;
                long j1111115 = j5;
                KeyboardActions keyboardActions19 = keyboardActions4;
                boolean z111 = z5;
                int i415 = i34;
                KeyboardOptions keyboardOptions18 = keyboardOptions2;
                BasicTextFieldKt.BasicTextField(value16, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs15, false, false, (TextStyle) null, keyboardOptions18, keyboardActions19, z111, i415, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
                composer3 = composerStartRestartGroup;
                if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(506332479);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                function9 = function7;
                if (function9 != null) {
                    composer3.startReplaceGroup(1589091571);
                    ComposerKt.sourceInformation(composer3, "102@3987L14");
                    function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(1589128089);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function8;
                f3 = f1113;
                i9 = iM9089getTextPjHm6EE;
                composer2 = composer3;
                function4 = function9;
                modifier3 = modifier18;
                f4 = f1114;
                j3 = j1111114;
                str2 = str18;
                j4 = j1111115;
                keyboardOptions3 = keyboardOptions18;
                keyboardActions2 = keyboardActions19;
                z3 = z111;
                i33 = i415;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                j3 = j;
                keyboardActions2 = keyboardActions;
                z3 = z;
                i33 = i2;
                function4 = function3;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                j4 = jM6622getTransparent0d7_KjU;
                keyboardOptions3 = keyboardOptions2;
                str2 = str;
                f3 = f;
                f4 = f2;
                function5 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i38 |= 805306368;
        i21 = i5 & 1024;
        if (i21 != 0) {
            i22 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i4 | i23;
        } else {
            i22 = i4;
        }
        i24 = i5 & 2048;
        if (i24 != 0) {
            i22 |= 48;
        } else if ((i4 & 48) != 0) {
            if (composerStartRestartGroup.changed(f2)) {
                i25 = 32;
            } else {
                i25 = 16;
            }
            i22 |= i25;
        }
        i26 = i22;
        i27 = i5 & 4096;
        if (i27 != 0) {
            i28 = i26 | 384;
        } else if ((i4 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i29 = 256;
            } else {
                i29 = 128;
            }
            i28 = i26 | i29;
        } else {
            i28 = i26;
        }
        i30 = i5 & 8192;
        if (i30 != 0) {
            i32 = i28 | 3072;
        } else {
            i31 = i28;
            if ((i4 & 3072) == 0) {
                i32 = i31 | (composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024);
            } else {
                i32 = i31;
            }
        }
        if ((i38 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i38 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "27@1099L6");
            if ((i3 & 1) != 0) {
                if (i39 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                    i38 &= -897;
                } else {
                    jM2990getPrimary0d7_KjU = j;
                }
                if (i6 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                }
                if (i8 != 0) {
                    iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                } else {
                    iM9089getTextPjHm6EE = i9;
                }
                if (i11 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                if (i13 != 0) {
                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions3 = keyboardActions;
                }
                if (i15 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i17 != 0) {
                    i34 = Integer.MAX_VALUE;
                } else {
                    i34 = i2;
                }
                if (i19 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i21 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i24 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i27 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i30 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                long j1111116 = jM6622getTransparent0d7_KjU;
                keyboardActions4 = keyboardActions3;
                z5 = z4;
                j5 = j1111116;
                j6 = jM2990getPrimary0d7_KjU;
            } else {
                if (i39 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    jM2990getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2990getPrimary0d7_KjU();
                    i38 &= -897;
                } else {
                    jM2990getPrimary0d7_KjU = j;
                }
                if (i6 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                }
                if (i8 != 0) {
                    iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                } else {
                    iM9089getTextPjHm6EE = i9;
                }
                if (i11 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                if (i13 != 0) {
                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions3 = keyboardActions;
                }
                if (i15 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i17 != 0) {
                    i34 = Integer.MAX_VALUE;
                } else {
                    i34 = i2;
                }
                if (i19 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i21 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i24 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i27 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i30 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                long j1111117 = jM6622getTransparent0d7_KjU;
                keyboardActions4 = keyboardActions3;
                z5 = z4;
                j5 = j1111117;
                j6 = jM2990getPrimary0d7_KjU;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-921558515, i38, i32, "com.cccis.cccone.app.ui.compose.component.RoundedTextField (RoundedTextField.kt:38)");
            }
            Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
            i35 = i38;
            i36 = i32;
            Modifier modifierClip16 = ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1454backgroundbw27NRU(BorderKt.m1466borderxT4_qwU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f), j6, RoundedCornerShapeKt.getCircleShape()), j5, RoundedCornerShapeKt.getCircleShape()), 0.0f, 0.0f, Dp.m9424constructorimpl(5.0f), 0.0f, 11, null), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically16, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier19 = modifier2;
            long j1111118 = j6;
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
            Composer composerM5689constructorimpl1111 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl1111, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl1111, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl1111, Integer.valueOf(iHashCode1111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl1111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl1111, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1587149391, "C51@2024L1913:RoundedTextField.kt#odpykx");
            function8 = function6;
            if (function8 != null) {
                composerStartRestartGroup.startReplaceGroup(1587111508);
                ComposerKt.sourceInformation(composerStartRestartGroup, "48@1991L13");
                function8.invoke(composerStartRestartGroup, Integer.valueOf((i36 >> 6) & 14));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1587147065);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f1115 = fM9424constructorimpl;
            float f1116 = fM9424constructorimpl2;
            Modifier modifierM2048paddingqDBjuR0$default16 = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance16, Modifier.INSTANCE, 1.0f, false, 2, null), f1115, 0.0f, f1116, 0.0f, 10, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default16);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl1112 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl1112, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl1112, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl1112, Integer.valueOf(iHashCode1112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl1112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl1112, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 504654574, "C61@2450L24,67@2704L582,55@2181L1119:RoundedTextField.kt#odpykx");
            String value17 = textState.getValue();
            Modifier modifierM2044padding3ABfNKs16 = PaddingKt.m2044padding3ABfNKs(boxScopeInstance16.align(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1401759387, "CC(remember):RoundedTextField.kt#9igjgp");
            if ((i35 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z6) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$0$0(textState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String str19 = str3;
            long j1111119 = j5;
            KeyboardActions keyboardActions110 = keyboardActions4;
            boolean z112 = z5;
            int i416 = i34;
            KeyboardOptions keyboardOptions19 = keyboardOptions2;
            BasicTextFieldKt.BasicTextField(value17, (Function1<? super String, Unit>) objRememberedValue, modifierM2044padding3ABfNKs16, false, false, (TextStyle) null, keyboardOptions19, keyboardActions110, z112, i416, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-311953594, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$0$0$1(textState, str3, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i35 << 3) & 2146959360, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31800);
            composer3 = composerStartRestartGroup;
            if (!KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                composer3.startReplaceGroup(506332479);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(506332479);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            function9 = function7;
            if (function9 != null) {
                composer3.startReplaceGroup(1589091571);
                ComposerKt.sourceInformation(composer3, "102@3987L14");
                function9.invoke(composer3, Integer.valueOf((i36 >> 9) & 14));
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(1589128089);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function8;
            f3 = f1115;
            i9 = iM9089getTextPjHm6EE;
            composer2 = composer3;
            function4 = function9;
            modifier3 = modifier19;
            f4 = f1116;
            j3 = j1111118;
            str2 = str19;
            j4 = j1111119;
            keyboardOptions3 = keyboardOptions19;
            keyboardActions2 = keyboardActions110;
            z3 = z112;
            i33 = i416;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            j3 = j;
            keyboardActions2 = keyboardActions;
            z3 = z;
            i33 = i2;
            function4 = function3;
            composer2 = composerStartRestartGroup;
            modifier3 = modifier2;
            j4 = jM6622getTransparent0d7_KjU;
            keyboardOptions3 = keyboardOptions2;
            str2 = str;
            f3 = f;
            f4 = f2;
            function5 = function2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RoundedTextFieldKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoundedTextFieldKt.RoundedTextField_VkzZp88$lambda$1(textState, modifier3, j3, j4, i9, keyboardOptions3, keyboardActions2, z3, i33, str2, f3, f4, function5, function4, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedTextField_VkzZp88$lambda$0$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedTextField_VkzZp88$lambda$0$0$1(MutableState mutableState, String str, Function2 it, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer2, "CN(it)68@2726L542:RoundedTextField.kt#odpykx");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changedInstance(it) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-311953594, i2, -1, "com.cccis.cccone.app.ui.compose.component.RoundedTextField.<anonymous>.<anonymous>.<anonymous> (RoundedTextField.kt:68)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -1635820792, "C79@3242L4:RoundedTextField.kt#odpykx");
            if (((CharSequence) mutableState.getValue()).length() == 0 && str != null) {
                composer2.startReplaceGroup(-1635737930);
                ComposerKt.sourceInformation(composer2, "72@2923L268");
                i3 = i2;
                TextKt.m3238Text4IGK_g(str, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131056);
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                i3 = i2;
                composer2.startReplaceGroup(-1635454590);
                composer2.endReplaceGroup();
            }
            it.invoke(composer2, Integer.valueOf(i3 & 14));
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
        return Unit.INSTANCE;
    }

    public static final String formatToPhone(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            throw new NumberFormatException("Phone number cannot be empty");
        }
        switch (str.length()) {
            case 1:
            case 2:
                return "(" + str;
            case 3:
                return "(" + str + ")";
            case 4:
            case 5:
            case 6:
                String strSubstring = str.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return "(" + strSubstring + ") " + strSubstring2;
            default:
                String strSubstring3 = str.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                String strSubstring4 = str.substring(3, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                String strSubstring5 = str.substring(6);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                return "(" + strSubstring3 + ") " + strSubstring4 + "-" + strSubstring5;
        }
    }
}
