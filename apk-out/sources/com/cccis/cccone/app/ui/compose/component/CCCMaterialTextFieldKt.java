package com.cccis.cccone.app.ui.compose.component;

import android.util.Patterns;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCMaterialTextField.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aÞ\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010!\u001a\r\u0010\"\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010#¨\u0006%²\u0006\n\u0010&\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"CCCMaterialTextField", "", "modifier", "Landroidx/compose/ui/Modifier;", "label", "", "value", "onTextChange", "Lkotlin/Function1;", "supportingText", "maxLength", "", "isRequired", "", "enabled", "isUsedForMenu", "isError", "inputFilters", "", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "trailingIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IZZZZLjava/util/List;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "TextFieldTest", "(Landroidx/compose/runtime/Composer;I)V", "Preview_CCCMaterialTextField", "androidApp", "isFocused", HintConstants.AUTOFILL_HINT_USERNAME, "isErrorInUsername"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCMaterialTextFieldKt {
    static final Unit CCCMaterialTextField$lambda$6(Modifier modifier, String str, String str2, Function1 function1, String str3, int i, boolean z, boolean z2, boolean z3, boolean z4, List list, VisualTransformation visualTransformation, Function2 function2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, MutableInteractionSource mutableInteractionSource, Function1 function3, int i2, int i3, int i4, Composer composer, int i5) {
        CCCMaterialTextField(modifier, str, str2, function1, str3, i, z, z2, z3, z4, list, visualTransformation, function2, keyboardOptions, keyboardActions, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    static final Unit Preview_CCCMaterialTextField$lambda$0(int i, Composer composer, int i2) {
        Preview_CCCMaterialTextField(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextFieldTest$lambda$7(int i, Composer composer, int i2) {
        TextFieldTest(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialTextField$lambda$1$0(TextLayoutResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0148  */
    /* JADX WARN: Code duplicated, block: B:102:0x014c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0156  */
    /* JADX WARN: Code duplicated, block: B:105:0x0159  */
    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0168  */
    /* JADX WARN: Code duplicated, block: B:111:0x016d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x017b  */
    /* JADX WARN: Code duplicated, block: B:116:0x017e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0183  */
    /* JADX WARN: Code duplicated, block: B:121:0x018f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0192  */
    /* JADX WARN: Code duplicated, block: B:124:0x0198  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:157:0x0200  */
    /* JADX WARN: Code duplicated, block: B:159:0x0206  */
    /* JADX WARN: Code duplicated, block: B:161:0x020c  */
    /* JADX WARN: Code duplicated, block: B:162:0x020f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0217  */
    /* JADX WARN: Code duplicated, block: B:167:0x021a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0220  */
    /* JADX WARN: Code duplicated, block: B:171:0x0226  */
    /* JADX WARN: Code duplicated, block: B:172:0x0229  */
    /* JADX WARN: Code duplicated, block: B:176:0x023d  */
    /* JADX WARN: Code duplicated, block: B:180:0x024a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0253 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0255  */
    /* JADX WARN: Code duplicated, block: B:185:0x025b  */
    /* JADX WARN: Code duplicated, block: B:187:0x025e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0261  */
    /* JADX WARN: Code duplicated, block: B:190:0x0264  */
    /* JADX WARN: Code duplicated, block: B:191:0x0268  */
    /* JADX WARN: Code duplicated, block: B:193:0x026b  */
    /* JADX WARN: Code duplicated, block: B:194:0x026e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0271  */
    /* JADX WARN: Code duplicated, block: B:198:0x0274  */
    /* JADX WARN: Code duplicated, block: B:199:0x0277  */
    /* JADX WARN: Code duplicated, block: B:201:0x027b  */
    /* JADX WARN: Code duplicated, block: B:202:0x027e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0282  */
    /* JADX WARN: Code duplicated, block: B:205:0x0286  */
    /* JADX WARN: Code duplicated, block: B:207:0x028a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0297  */
    /* JADX WARN: Code duplicated, block: B:210:0x029d  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:214:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:217:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:222:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:224:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:227:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:229:0x0303  */
    /* JADX WARN: Code duplicated, block: B:231:0x0314  */
    /* JADX WARN: Code duplicated, block: B:234:0x031c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0341  */
    /* JADX WARN: Code duplicated, block: B:238:0x0343  */
    /* JADX WARN: Code duplicated, block: B:241:0x034d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0357  */
    /* JADX WARN: Code duplicated, block: B:246:0x035f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0403  */
    /* JADX WARN: Code duplicated, block: B:251:0x041c  */
    /* JADX WARN: Code duplicated, block: B:254:0x043e  */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    /* JADX WARN: Code duplicated, block: B:91:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:99:0x013f  */
    public static final void CCCMaterialTextField(Modifier modifier, final String label, final String value, final Function1<? super String, Unit> onTextChange, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, List<? extends ITextInputFilter> list, VisualTransformation visualTransformation, Function2<? super Composer, ? super Integer, Unit> function2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, MutableInteractionSource mutableInteractionSource, Function1<? super TextLayoutResult, Unit> function1, Composer composer, final int i2, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        String str2;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        boolean z6;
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
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z7;
        Composer composer2;
        final boolean z8;
        final boolean z9;
        final List<? extends ITextInputFilter> list2;
        final MutableInteractionSource mutableInteractionSource2;
        final Function1<? super TextLayoutResult, Unit> function3;
        final Modifier modifier3;
        final String str3;
        final boolean z10;
        final int i39;
        final boolean z11;
        final VisualTransformation visualTransformation2;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        final KeyboardOptions keyboardOptions2;
        final KeyboardActions keyboardActions2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        final String str4;
        final int i40;
        final boolean z12;
        boolean z13;
        final boolean z14;
        List<? extends ITextInputFilter> list3;
        int i41;
        VisualTransformation none;
        KeyboardOptions keyboardOptions3;
        KeyboardActions keyboardActions3;
        MutableInteractionSource mutableInteractionSource3;
        Function1<? super TextLayoutResult, Unit> function5;
        boolean z15;
        boolean z16;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(453136752);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCMaterialTextField)N(modifier,label,value,onTextChange,supportingText,maxLength,isRequired,enabled,isUsedForMenu,isError,inputFilters,visualTransformation,trailingIcon,keyboardOptions,keyboardActions,interactionSource,onTextLayout)47@2016L39,48@2104L2,50@2151L25,54@2243L55,55@2316L311,65@2718L168,52@2182L1121:CCCMaterialTextField.kt#odpykx");
        int i42 = i4 & 1;
        if (i42 != 0) {
            i5 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(label) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(value) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onTextChange) ? 2048 : 1024;
        }
        int i43 = i4 & 16;
        if (i43 == 0) {
            if ((i2 & 24576) == 0) {
                str2 = str;
                i5 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i7 = i;
            } else {
                i7 = i;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                i5 |= 1572864;
                z5 = z;
            } else {
                z5 = z;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
            }
            i11 = i4 & 128;
            if (i11 != 0) {
                i5 |= 12582912;
                z6 = z2;
            } else {
                z6 = z2;
                if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 256;
            if (i13 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i5 |= i14;
                }
                i15 = i4 & 512;
                if (i15 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = 268435456;
                        }
                        i5 |= i16;
                    }
                    i17 = i4 & 1024;
                    if (i17 != 0) {
                        i18 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(list)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i3 | i19;
                    } else {
                        i18 = i3;
                    }
                    i20 = i4 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(visualTransformation)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i4 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i3 & 384) != 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i24 |= i26;
                        }
                        i25 = i24;
                    }
                    i27 = i4 & 8192;
                    if (i27 != 0) {
                        i29 = i25 | 3072;
                    } else {
                        i28 = i25;
                        if ((i3 & 3072) != 0) {
                            if (composerStartRestartGroup.changed(keyboardOptions)) {
                                i30 = 2048;
                            } else {
                                i30 = 1024;
                            }
                            i28 |= i30;
                        }
                        i29 = i28;
                    }
                    i31 = i4 & 16384;
                    if (i31 != 0) {
                        i33 = i29 | 24576;
                    } else {
                        i32 = i29;
                        if ((i3 & 24576) == 0) {
                            i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                        } else {
                            i33 = i32;
                        }
                    }
                    i34 = i4 & 32768;
                    if (i34 != 0) {
                        i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i35 = 131072;
                        } else {
                            i35 = 65536;
                        }
                        i33 |= i35;
                    }
                    i36 = i4 & 65536;
                    if (i36 != 0) {
                        i33 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i37 = 1048576;
                        } else {
                            i37 = 524288;
                        }
                        i33 |= i37;
                    }
                    i38 = i33;
                    if ((i5 & 306783379) == 306783378 || (599187 & i38) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z8 = z3;
                        z9 = z4;
                        list2 = list;
                        mutableInteractionSource2 = mutableInteractionSource;
                        function3 = function1;
                        modifier3 = modifier2;
                        str3 = str2;
                        z10 = z6;
                        i39 = i7;
                        z11 = z5;
                        visualTransformation2 = visualTransformation;
                        function4 = function2;
                        keyboardOptions2 = keyboardOptions;
                        keyboardActions2 = keyboardActions;
                    } else {
                        if (i42 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i43 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i7;
                        }
                        if (i9 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            z13 = false;
                        } else {
                            z13 = z3;
                        }
                        if (i15 != 0) {
                            z14 = false;
                        } else {
                            z14 = z4;
                        }
                        if (i17 != 0) {
                            list3 = null;
                        } else {
                            list3 = list;
                        }
                        if (i20 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                            i41 = i23;
                        } else {
                            i41 = i23;
                            none = visualTransformation;
                        }
                        if (i41 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i27 != 0) {
                            keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                        } else {
                            keyboardOptions3 = keyboardOptions;
                        }
                        if (i31 != 0) {
                            keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions3 = keyboardActions;
                        }
                        if (i34 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (i36 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function5 = (Function1) objRememberedValue2;
                        } else {
                            function5 = function1;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                        }
                        final State<Boolean> stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                        boolean z17 = !z6;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        if ((458752 & i5) == 131072) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i5 & 7168) == 2048);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z16 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        int i44 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                        int i45 = i38 << 9;
                        int i46 = i44 | (3670016 & i45) | (i45 & 29360128);
                        int i47 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                        int i48 = i40;
                        boolean z18 = z13;
                        boolean z19 = z14;
                        composer2 = composerStartRestartGroup;
                        boolean z20 = z6;
                        String str5 = str4;
                        Modifier modifier5 = modifier4;
                        boolean z21 = z12;
                        CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier5, z20, z17, z18, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z19, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i46, i47, 104340288);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str3 = str5;
                        modifier3 = modifier5;
                        z11 = z21;
                        z8 = z18;
                        z9 = z19;
                        visualTransformation2 = none;
                        keyboardOptions2 = keyboardOptions3;
                        keyboardActions2 = keyboardActions3;
                        list2 = list3;
                        function3 = function5;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        z10 = z20;
                        i39 = i48;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i17 = i4 & 1024;
                if (i17 != 0) {
                    i18 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(list)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i3 | i19;
                } else {
                    i18 = i3;
                }
                i20 = i4 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i4 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i3 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                i27 = i4 & 8192;
                if (i27 != 0) {
                    i29 = i25 | 3072;
                } else {
                    i28 = i25;
                    if ((i3 & 3072) != 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i29 = i28;
                }
                i31 = i4 & 16384;
                if (i31 != 0) {
                    i33 = i29 | 24576;
                } else {
                    i32 = i29;
                    if ((i3 & 24576) == 0) {
                        i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                    } else {
                        i33 = i32;
                    }
                }
                i34 = i4 & 32768;
                if (i34 != 0) {
                    i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i35 = 131072;
                    } else {
                        i35 = 65536;
                    }
                    i33 |= i35;
                }
                i36 = i4 & 65536;
                if (i36 != 0) {
                    i33 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i37 = 1048576;
                    } else {
                        i37 = 524288;
                    }
                    i33 |= i37;
                }
                i38 = i33;
                if ((i5 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z3;
                    z9 = z4;
                    list2 = list;
                    mutableInteractionSource2 = mutableInteractionSource;
                    function3 = function1;
                    modifier3 = modifier2;
                    str3 = str2;
                    z10 = z6;
                    i39 = i7;
                    z11 = z5;
                    visualTransformation2 = visualTransformation;
                    function4 = function2;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                } else {
                    if (i42 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i43 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i7;
                    }
                    if (i9 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z3;
                    }
                    if (i15 != 0) {
                        z14 = false;
                    } else {
                        z14 = z4;
                    }
                    if (i17 != 0) {
                        list3 = null;
                    } else {
                        list3 = list;
                    }
                    if (i20 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                        i41 = i23;
                    } else {
                        i41 = i23;
                        none = visualTransformation;
                    }
                    if (i41 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i27 != 0) {
                        keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                    } else {
                        keyboardOptions3 = keyboardOptions;
                    }
                    if (i31 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i34 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (i36 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                    }
                    final State stateCollectIsFocusedAsState2 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                    boolean z110 = !z6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    if ((458752 & i5) == 131072) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i5 & 7168) == 2048);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z16) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i49 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                    int i410 = i38 << 9;
                    int i411 = i49 | (3670016 & i410) | (i410 & 29360128);
                    int i412 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                    int i413 = i40;
                    boolean z111 = z13;
                    boolean z112 = z14;
                    composer2 = composerStartRestartGroup;
                    boolean z22 = z6;
                    String str6 = str4;
                    Modifier modifier6 = modifier4;
                    boolean z23 = z12;
                    CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier6, z22, z110, z111, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState2, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z112, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i411, i412, 104340288);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str6;
                    modifier3 = modifier6;
                    z11 = z23;
                    z8 = z111;
                    z9 = z112;
                    visualTransformation2 = none;
                    keyboardOptions2 = keyboardOptions3;
                    keyboardActions2 = keyboardActions3;
                    list2 = list3;
                    function3 = function5;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    z10 = z22;
                    i39 = i413;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            i15 = i4 & 512;
            if (i15 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = 268435456;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 1024;
                if (i17 != 0) {
                    i18 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(list)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i3 | i19;
                } else {
                    i18 = i3;
                }
                i20 = i4 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i4 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i3 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                i27 = i4 & 8192;
                if (i27 != 0) {
                    i29 = i25 | 3072;
                } else {
                    i28 = i25;
                    if ((i3 & 3072) != 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i29 = i28;
                }
                i31 = i4 & 16384;
                if (i31 != 0) {
                    i33 = i29 | 24576;
                } else {
                    i32 = i29;
                    if ((i3 & 24576) == 0) {
                        i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                    } else {
                        i33 = i32;
                    }
                }
                i34 = i4 & 32768;
                if (i34 != 0) {
                    i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i35 = 131072;
                    } else {
                        i35 = 65536;
                    }
                    i33 |= i35;
                }
                i36 = i4 & 65536;
                if (i36 != 0) {
                    i33 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i37 = 1048576;
                    } else {
                        i37 = 524288;
                    }
                    i33 |= i37;
                }
                i38 = i33;
                if ((i5 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z3;
                    z9 = z4;
                    list2 = list;
                    mutableInteractionSource2 = mutableInteractionSource;
                    function3 = function1;
                    modifier3 = modifier2;
                    str3 = str2;
                    z10 = z6;
                    i39 = i7;
                    z11 = z5;
                    visualTransformation2 = visualTransformation;
                    function4 = function2;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                } else {
                    if (i42 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i43 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i7;
                    }
                    if (i9 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z3;
                    }
                    if (i15 != 0) {
                        z14 = false;
                    } else {
                        z14 = z4;
                    }
                    if (i17 != 0) {
                        list3 = null;
                    } else {
                        list3 = list;
                    }
                    if (i20 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                        i41 = i23;
                    } else {
                        i41 = i23;
                        none = visualTransformation;
                    }
                    if (i41 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i27 != 0) {
                        keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                    } else {
                        keyboardOptions3 = keyboardOptions;
                    }
                    if (i31 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i34 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (i36 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                    }
                    final State stateCollectIsFocusedAsState3 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                    boolean z113 = !z6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    if ((458752 & i5) == 131072) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i5 & 7168) == 2048);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z16) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i414 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                    int i415 = i38 << 9;
                    int i416 = i414 | (3670016 & i415) | (i415 & 29360128);
                    int i417 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                    int i418 = i40;
                    boolean z114 = z13;
                    boolean z115 = z14;
                    composer2 = composerStartRestartGroup;
                    boolean z24 = z6;
                    String str7 = str4;
                    Modifier modifier7 = modifier4;
                    boolean z25 = z12;
                    CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier7, z24, z113, z114, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState3, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z115, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i416, i417, 104340288);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str7;
                    modifier3 = modifier7;
                    z11 = z25;
                    z8 = z114;
                    z9 = z115;
                    visualTransformation2 = none;
                    keyboardOptions2 = keyboardOptions3;
                    keyboardActions2 = keyboardActions3;
                    list2 = list3;
                    function3 = function5;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    z10 = z24;
                    i39 = i418;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i17 = i4 & 1024;
            if (i17 != 0) {
                i18 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(list)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i3 | i19;
            } else {
                i18 = i3;
            }
            i20 = i4 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i4 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i3 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            i27 = i4 & 8192;
            if (i27 != 0) {
                i29 = i25 | 3072;
            } else {
                i28 = i25;
                if ((i3 & 3072) != 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i29 = i28;
            }
            i31 = i4 & 16384;
            if (i31 != 0) {
                i33 = i29 | 24576;
            } else {
                i32 = i29;
                if ((i3 & 24576) == 0) {
                    i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                } else {
                    i33 = i32;
                }
            }
            i34 = i4 & 32768;
            if (i34 != 0) {
                i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i35 = 131072;
                } else {
                    i35 = 65536;
                }
                i33 |= i35;
            }
            i36 = i4 & 65536;
            if (i36 != 0) {
                i33 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i37 = 1048576;
                } else {
                    i37 = 524288;
                }
                i33 |= i37;
            }
            i38 = i33;
            if ((i5 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z3;
                z9 = z4;
                list2 = list;
                mutableInteractionSource2 = mutableInteractionSource;
                function3 = function1;
                modifier3 = modifier2;
                str3 = str2;
                z10 = z6;
                i39 = i7;
                z11 = z5;
                visualTransformation2 = visualTransformation;
                function4 = function2;
                keyboardOptions2 = keyboardOptions;
                keyboardActions2 = keyboardActions;
            } else {
                if (i42 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i43 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i7;
                }
                if (i9 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z3;
                }
                if (i15 != 0) {
                    z14 = false;
                } else {
                    z14 = z4;
                }
                if (i17 != 0) {
                    list3 = null;
                } else {
                    list3 = list;
                }
                if (i20 != 0) {
                    none = VisualTransformation.INSTANCE.getNone();
                    i41 = i23;
                } else {
                    i41 = i23;
                    none = visualTransformation;
                }
                if (i41 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i27 != 0) {
                    keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                } else {
                    keyboardOptions3 = keyboardOptions;
                }
                if (i31 != 0) {
                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions3 = keyboardActions;
                }
                if (i34 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (i36 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                }
                final State stateCollectIsFocusedAsState4 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                boolean z116 = !z6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                if ((458752 & i5) == 131072) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i5 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z16) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i419 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                int i4110 = i38 << 9;
                int i4111 = i419 | (3670016 & i4110) | (i4110 & 29360128);
                int i4112 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                int i4113 = i40;
                boolean z117 = z13;
                boolean z118 = z14;
                composer2 = composerStartRestartGroup;
                boolean z26 = z6;
                String str8 = str4;
                Modifier modifier8 = modifier4;
                boolean z27 = z12;
                CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier8, z26, z116, z117, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState4, z12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), z118, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i4111, i4112, 104340288);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str8;
                modifier3 = modifier8;
                z11 = z27;
                z8 = z117;
                z9 = z118;
                visualTransformation2 = none;
                keyboardOptions2 = keyboardOptions3;
                keyboardActions2 = keyboardActions3;
                list2 = list3;
                function3 = function5;
                mutableInteractionSource2 = mutableInteractionSource3;
                z10 = z26;
                i39 = i4113;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        str2 = str;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i7 = i;
        } else {
            i7 = i;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(i7)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
        }
        i9 = i4 & 64;
        if (i9 != 0) {
            i5 |= 1572864;
            z5 = z;
        } else {
            z5 = z;
            if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
        }
        i11 = i4 & 128;
        if (i11 != 0) {
            i5 |= 12582912;
            z6 = z2;
        } else {
            z6 = z2;
            if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z6)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
        }
        i13 = i4 & 256;
        if (i13 != 0) {
            if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i5 |= i14;
            }
            i15 = i4 & 512;
            if (i15 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = 268435456;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 1024;
                if (i17 != 0) {
                    i18 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(list)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i3 | i19;
                } else {
                    i18 = i3;
                }
                i20 = i4 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i4 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i3 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                i27 = i4 & 8192;
                if (i27 != 0) {
                    i29 = i25 | 3072;
                } else {
                    i28 = i25;
                    if ((i3 & 3072) != 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i29 = i28;
                }
                i31 = i4 & 16384;
                if (i31 != 0) {
                    i33 = i29 | 24576;
                } else {
                    i32 = i29;
                    if ((i3 & 24576) == 0) {
                        i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                    } else {
                        i33 = i32;
                    }
                }
                i34 = i4 & 32768;
                if (i34 != 0) {
                    i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i35 = 131072;
                    } else {
                        i35 = 65536;
                    }
                    i33 |= i35;
                }
                i36 = i4 & 65536;
                if (i36 != 0) {
                    i33 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i37 = 1048576;
                    } else {
                        i37 = 524288;
                    }
                    i33 |= i37;
                }
                i38 = i33;
                if ((i5 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z3;
                    z9 = z4;
                    list2 = list;
                    mutableInteractionSource2 = mutableInteractionSource;
                    function3 = function1;
                    modifier3 = modifier2;
                    str3 = str2;
                    z10 = z6;
                    i39 = i7;
                    z11 = z5;
                    visualTransformation2 = visualTransformation;
                    function4 = function2;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                } else {
                    if (i42 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i43 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i7;
                    }
                    if (i9 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z3;
                    }
                    if (i15 != 0) {
                        z14 = false;
                    } else {
                        z14 = z4;
                    }
                    if (i17 != 0) {
                        list3 = null;
                    } else {
                        list3 = list;
                    }
                    if (i20 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                        i41 = i23;
                    } else {
                        i41 = i23;
                        none = visualTransformation;
                    }
                    if (i41 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i27 != 0) {
                        keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                    } else {
                        keyboardOptions3 = keyboardOptions;
                    }
                    if (i31 != 0) {
                        keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions3 = keyboardActions;
                    }
                    if (i34 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (i36 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                    }
                    final State stateCollectIsFocusedAsState5 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                    boolean z119 = !z6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    if ((458752 & i5) == 131072) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i5 & 7168) == 2048);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z16) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i4114 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                    int i4115 = i38 << 9;
                    int i4116 = i4114 | (3670016 & i4115) | (i4115 & 29360128);
                    int i4117 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                    int i4118 = i40;
                    boolean z1110 = z13;
                    boolean z1111 = z14;
                    composer2 = composerStartRestartGroup;
                    boolean z28 = z6;
                    String str9 = str4;
                    Modifier modifier9 = modifier4;
                    boolean z29 = z12;
                    CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier9, z28, z119, z1110, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState5, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z1111, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i4116, i4117, 104340288);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str9;
                    modifier3 = modifier9;
                    z11 = z29;
                    z8 = z1110;
                    z9 = z1111;
                    visualTransformation2 = none;
                    keyboardOptions2 = keyboardOptions3;
                    keyboardActions2 = keyboardActions3;
                    list2 = list3;
                    function3 = function5;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    z10 = z28;
                    i39 = i4118;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i17 = i4 & 1024;
            if (i17 != 0) {
                i18 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(list)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i3 | i19;
            } else {
                i18 = i3;
            }
            i20 = i4 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i4 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i3 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            i27 = i4 & 8192;
            if (i27 != 0) {
                i29 = i25 | 3072;
            } else {
                i28 = i25;
                if ((i3 & 3072) != 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i29 = i28;
            }
            i31 = i4 & 16384;
            if (i31 != 0) {
                i33 = i29 | 24576;
            } else {
                i32 = i29;
                if ((i3 & 24576) == 0) {
                    i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                } else {
                    i33 = i32;
                }
            }
            i34 = i4 & 32768;
            if (i34 != 0) {
                i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i35 = 131072;
                } else {
                    i35 = 65536;
                }
                i33 |= i35;
            }
            i36 = i4 & 65536;
            if (i36 != 0) {
                i33 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i37 = 1048576;
                } else {
                    i37 = 524288;
                }
                i33 |= i37;
            }
            i38 = i33;
            if ((i5 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z3;
                z9 = z4;
                list2 = list;
                mutableInteractionSource2 = mutableInteractionSource;
                function3 = function1;
                modifier3 = modifier2;
                str3 = str2;
                z10 = z6;
                i39 = i7;
                z11 = z5;
                visualTransformation2 = visualTransformation;
                function4 = function2;
                keyboardOptions2 = keyboardOptions;
                keyboardActions2 = keyboardActions;
            } else {
                if (i42 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i43 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i7;
                }
                if (i9 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z3;
                }
                if (i15 != 0) {
                    z14 = false;
                } else {
                    z14 = z4;
                }
                if (i17 != 0) {
                    list3 = null;
                } else {
                    list3 = list;
                }
                if (i20 != 0) {
                    none = VisualTransformation.INSTANCE.getNone();
                    i41 = i23;
                } else {
                    i41 = i23;
                    none = visualTransformation;
                }
                if (i41 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i27 != 0) {
                    keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                } else {
                    keyboardOptions3 = keyboardOptions;
                }
                if (i31 != 0) {
                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions3 = keyboardActions;
                }
                if (i34 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (i36 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                }
                final State stateCollectIsFocusedAsState6 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                boolean z1112 = !z6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                if ((458752 & i5) == 131072) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i5 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z16) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i4119 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                int i41110 = i38 << 9;
                int i41111 = i4119 | (3670016 & i41110) | (i41110 & 29360128);
                int i41112 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                int i41113 = i40;
                boolean z1113 = z13;
                boolean z1114 = z14;
                composer2 = composerStartRestartGroup;
                boolean z210 = z6;
                String str10 = str4;
                Modifier modifier10 = modifier4;
                boolean z211 = z12;
                CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier10, z210, z1112, z1113, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState6, z12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), z1114, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i41111, i41112, 104340288);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str10;
                modifier3 = modifier10;
                z11 = z211;
                z8 = z1113;
                z9 = z1114;
                visualTransformation2 = none;
                keyboardOptions2 = keyboardOptions3;
                keyboardActions2 = keyboardActions3;
                list2 = list3;
                function3 = function5;
                mutableInteractionSource2 = mutableInteractionSource3;
                z10 = z210;
                i39 = i41113;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 100663296;
        i15 = i4 & 512;
        if (i15 != 0) {
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i16 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i16 = 268435456;
                }
                i5 |= i16;
            }
            i17 = i4 & 1024;
            if (i17 != 0) {
                i18 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(list)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i3 | i19;
            } else {
                i18 = i3;
            }
            i20 = i4 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i4 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i3 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            i27 = i4 & 8192;
            if (i27 != 0) {
                i29 = i25 | 3072;
            } else {
                i28 = i25;
                if ((i3 & 3072) != 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i29 = i28;
            }
            i31 = i4 & 16384;
            if (i31 != 0) {
                i33 = i29 | 24576;
            } else {
                i32 = i29;
                if ((i3 & 24576) == 0) {
                    i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
                } else {
                    i33 = i32;
                }
            }
            i34 = i4 & 32768;
            if (i34 != 0) {
                i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i35 = 131072;
                } else {
                    i35 = 65536;
                }
                i33 |= i35;
            }
            i36 = i4 & 65536;
            if (i36 != 0) {
                i33 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i37 = 1048576;
                } else {
                    i37 = 524288;
                }
                i33 |= i37;
            }
            i38 = i33;
            if ((i5 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z3;
                z9 = z4;
                list2 = list;
                mutableInteractionSource2 = mutableInteractionSource;
                function3 = function1;
                modifier3 = modifier2;
                str3 = str2;
                z10 = z6;
                i39 = i7;
                z11 = z5;
                visualTransformation2 = visualTransformation;
                function4 = function2;
                keyboardOptions2 = keyboardOptions;
                keyboardActions2 = keyboardActions;
            } else {
                if (i42 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i43 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i7;
                }
                if (i9 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z3;
                }
                if (i15 != 0) {
                    z14 = false;
                } else {
                    z14 = z4;
                }
                if (i17 != 0) {
                    list3 = null;
                } else {
                    list3 = list;
                }
                if (i20 != 0) {
                    none = VisualTransformation.INSTANCE.getNone();
                    i41 = i23;
                } else {
                    i41 = i23;
                    none = visualTransformation;
                }
                if (i41 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i27 != 0) {
                    keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
                } else {
                    keyboardOptions3 = keyboardOptions;
                }
                if (i31 != 0) {
                    keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions3 = keyboardActions;
                }
                if (i34 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (i36 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
                }
                final State stateCollectIsFocusedAsState7 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
                boolean z1115 = !z6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                if ((458752 & i5) == 131072) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i5 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z16) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i41114 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
                int i41115 = i38 << 9;
                int i41116 = i41114 | (3670016 & i41115) | (i41115 & 29360128);
                int i41117 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
                int i41118 = i40;
                boolean z1116 = z13;
                boolean z1117 = z14;
                composer2 = composerStartRestartGroup;
                boolean z212 = z6;
                String str11 = str4;
                Modifier modifier11 = modifier4;
                boolean z213 = z12;
                CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier11, z212, z1115, z1116, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState7, z12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), z1117, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i41116, i41117, 104340288);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str11;
                modifier3 = modifier11;
                z11 = z213;
                z8 = z1116;
                z9 = z1117;
                visualTransformation2 = none;
                keyboardOptions2 = keyboardOptions3;
                keyboardActions2 = keyboardActions3;
                list2 = list3;
                function3 = function5;
                mutableInteractionSource2 = mutableInteractionSource3;
                z10 = z212;
                i39 = i41118;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 805306368;
        i17 = i4 & 1024;
        if (i17 != 0) {
            i18 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(list)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i3 | i19;
        } else {
            i18 = i3;
        }
        i20 = i4 & 2048;
        if (i20 != 0) {
            i18 |= 48;
        } else if ((i3 & 48) != 0) {
            if (composerStartRestartGroup.changed(visualTransformation)) {
                i21 = 32;
            } else {
                i21 = 16;
            }
            i18 |= i21;
        }
        i22 = i18;
        i23 = i4 & 4096;
        if (i23 != 0) {
            i25 = i22 | 384;
        } else {
            i24 = i22;
            if ((i3 & 384) != 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i24 |= i26;
            }
            i25 = i24;
        }
        i27 = i4 & 8192;
        if (i27 != 0) {
            i29 = i25 | 3072;
        } else {
            i28 = i25;
            if ((i3 & 3072) != 0) {
                if (composerStartRestartGroup.changed(keyboardOptions)) {
                    i30 = 2048;
                } else {
                    i30 = 1024;
                }
                i28 |= i30;
            }
            i29 = i28;
        }
        i31 = i4 & 16384;
        if (i31 != 0) {
            i33 = i29 | 24576;
        } else {
            i32 = i29;
            if ((i3 & 24576) == 0) {
                i33 = i32 | (composerStartRestartGroup.changed(keyboardActions) ? 16384 : 8192);
            } else {
                i33 = i32;
            }
        }
        i34 = i4 & 32768;
        if (i34 != 0) {
            i33 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                i35 = 131072;
            } else {
                i35 = 65536;
            }
            i33 |= i35;
        }
        i36 = i4 & 65536;
        if (i36 != 0) {
            i33 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i37 = 1048576;
            } else {
                i37 = 524288;
            }
            i33 |= i37;
        }
        i38 = i33;
        if ((i5 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i5 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z8 = z3;
            z9 = z4;
            list2 = list;
            mutableInteractionSource2 = mutableInteractionSource;
            function3 = function1;
            modifier3 = modifier2;
            str3 = str2;
            z10 = z6;
            i39 = i7;
            z11 = z5;
            visualTransformation2 = visualTransformation;
            function4 = function2;
            keyboardOptions2 = keyboardOptions;
            keyboardActions2 = keyboardActions;
        } else {
            if (i42 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i43 != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            if (i6 != 0) {
                i40 = Integer.MAX_VALUE;
            } else {
                i40 = i7;
            }
            if (i9 != 0) {
                z12 = false;
            } else {
                z12 = z5;
            }
            if (i11 != 0) {
                z6 = true;
            }
            if (i13 != 0) {
                z13 = false;
            } else {
                z13 = z3;
            }
            if (i15 != 0) {
                z14 = false;
            } else {
                z14 = z4;
            }
            if (i17 != 0) {
                list3 = null;
            } else {
                list3 = list;
            }
            if (i20 != 0) {
                none = VisualTransformation.INSTANCE.getNone();
                i41 = i23;
            } else {
                i41 = i23;
                none = visualTransformation;
            }
            if (i41 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i27 != 0) {
                keyboardOptions3 = KeyboardOptions.INSTANCE.getDefault();
            } else {
                keyboardOptions3 = keyboardOptions;
            }
            if (i31 != 0) {
                keyboardActions3 = KeyboardActions.INSTANCE.getDefault();
            } else {
                keyboardActions3 = keyboardActions;
            }
            if (i34 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672743831, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
            } else {
                mutableInteractionSource3 = mutableInteractionSource;
            }
            if (i36 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672746610, "CC(remember):CCCMaterialTextField.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$1$0((TextLayoutResult) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function5 = (Function1) objRememberedValue2;
            } else {
                function5 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(453136752, i5, i38, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField (CCCMaterialTextField.kt:49)");
            }
            final State stateCollectIsFocusedAsState8 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i38 >> 15) & 14);
            boolean z1118 = !z6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1672751111, "CC(remember):CCCMaterialTextField.kt#9igjgp");
            if ((458752 & i5) == 131072) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | ((i5 & 7168) == 2048);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z16) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$3$0(i40, onTextChange, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i41119 = ((i38 >> 6) & 14) | 100666368 | ((i5 >> 15) & 57344) | ((i38 << 12) & 458752);
            int i411110 = i38 << 9;
            int i411111 = i41119 | (3670016 & i411110) | (i411110 & 29360128);
            int i411112 = ((i38 << 6) & 896) | ((i38 >> 9) & 7168) | ((i38 >> 3) & 57344);
            int i411113 = i40;
            boolean z1119 = z13;
            boolean z11110 = z14;
            composer2 = composerStartRestartGroup;
            boolean z214 = z6;
            String str12 = str4;
            Modifier modifier12 = modifier4;
            boolean z215 = z12;
            CCCTextFieldKt.CCCTextField(value, (Function1) objRememberedValue, modifier12, z214, z1118, z1119, null, ComposableLambdaKt.rememberComposableLambda(1849330638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$4(label, value, stateCollectIsFocusedAsState8, z12, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, function4, null, null, ComposableLambdaKt.rememberComposableLambda(-1781393631, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$5(z14, str4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), z11110, none, keyboardOptions3, keyboardActions3, true, 0, 0, false, list3, function5, mutableInteractionSource3, null, null, composer2, ((i5 >> 6) & 14) | 12582912 | ((i5 << 6) & 896) | ((i5 >> 12) & 7168) | ((i5 >> 9) & 458752), i411111, i411112, 104340288);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str12;
            modifier3 = modifier12;
            z11 = z215;
            z8 = z1119;
            z9 = z11110;
            visualTransformation2 = none;
            keyboardOptions2 = keyboardOptions3;
            keyboardActions2 = keyboardActions3;
            list2 = list3;
            function3 = function5;
            mutableInteractionSource2 = mutableInteractionSource3;
            z10 = z214;
            i39 = i411113;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialTextFieldKt.CCCMaterialTextField$lambda$6(modifier3, label, value, onTextChange, str3, i39, z11, z10, z8, z9, list2, visualTransformation2, function4, keyboardOptions2, keyboardActions2, mutableInteractionSource2, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialTextField$lambda$3$0(int i, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= i) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    static final Unit CCCMaterialTextField$lambda$4(String str, String str2, State state, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCMaterialTextField.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1849330638, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField.<anonymous> (CCCMaterialTextField.kt:56)");
            }
            if (str.length() > 0) {
                composer.startReplaceGroup(1863576717);
                ComposerKt.sourceInformation(composer, "57@2372L231");
                Modifier modifierM2004offsetVpY3zN4$default = OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, 0.0f, (str2.length() != 0 || CCCMaterialTextField$lambda$2(state)) ? Dp.m9424constructorimpl(0.0f) : CCCTextFieldKt.getLabelOffsetInY(), 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2004offsetVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, -764626888, "C58@2491L29:CCCMaterialTextField.kt#odpykx");
                TextKt.m4297TextNvy7gAk(str, null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262126);
                Composer composer2 = composer;
                if (z) {
                    composer2.startReplaceGroup(-1548683991);
                    ComposerKt.sourceInformation(composer2, "59@2557L28");
                    TextKt.m4297TextNvy7gAk(" *", null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262126);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(-764536555);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1863829460);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CCCMaterialTextField$lambda$5(boolean z, String str, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C:CCCMaterialTextField.kt#odpykx");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1781393631, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialTextField.<anonymous> (CCCMaterialTextField.kt:66)");
            }
            if (!z || str.length() <= 0) {
                composer2.startReplaceGroup(-881595007);
            } else {
                composer2.startReplaceGroup(1772674165);
                ComposerKt.sourceInformation(composer2, "67@2792L84");
                TextKt.m4297TextNvy7gAk(str, OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, CCCTextFieldKt.getSupportingTextOffsetInX(), 0.0f, 2, null), 0L, null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24624, 0, 262124);
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TextFieldTest(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1194537339);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextFieldTest)85@3361L43,89@3435L46,95@3558L126,93@3487L438:CCCMaterialTextField.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1194537339, i, -1, "com.cccis.cccone.app.ui.compose.component.TextFieldTest (CCCMaterialTextField.kt:84)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1194116134, "CC(remember):CCCMaterialTextField.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1194118505, "CC(remember):CCCMaterialTextField.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strTextFieldTest$lambda$1 = TextFieldTest$lambda$1(mutableState);
            boolean zTextFieldTest$lambda$4 = TextFieldTest$lambda$4(mutableState2);
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1194122521, "CC(remember):CCCMaterialTextField.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCMaterialTextFieldKt.TextFieldTest$lambda$6$0(mutableState, mutableState2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            CCCMaterialTextField(modifierM2044padding3ABfNKs, "User Email", strTextFieldTest$lambda$1, (Function1) objRememberedValue3, "Enter a valid email address", 0, true, false, false, zTextFieldTest$lambda$4, null, null, null, null, null, null, null, composer2, 1600566, 0, 130464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialTextFieldKt.TextFieldTest$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String TextFieldTest$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TextFieldTest$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TextFieldTest$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldTest$lambda$6$0(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        TextFieldTest$lambda$5(mutableState2, !Patterns.EMAIL_ADDRESS.matcher(TextFieldTest$lambda$1(mutableState)).matches());
        return Unit.INSTANCE;
    }

    public static final void Preview_CCCMaterialTextField(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-994171420);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CCCMaterialTextField)112@4014L171:CCCMaterialTextField.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-994171420, i, -1, "com.cccis.cccone.app.ui.compose.component.Preview_CCCMaterialTextField (CCCMaterialTextField.kt:111)");
            }
            ThemeKt.CCCOneTheme(false, ComposableSingletons$CCCMaterialTextFieldKt.INSTANCE.getLambda$1939037310$androidApp(), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialTextFieldKt.Preview_CCCMaterialTextField$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CCCMaterialTextField$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
