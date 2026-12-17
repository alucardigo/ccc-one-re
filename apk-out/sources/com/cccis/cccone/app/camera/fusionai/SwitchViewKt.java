package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwitchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"SwitchView", "", FirebaseAnalytics.Param.ITEMS, "", "", "selectedItem", "onItemSelected", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "itemWidth", "Landroidx/compose/ui/unit/Dp;", "itemHeight", "cornerRadius", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "selectedTextColor", "unselectedTextColor", "borderColor", "borderWidth", "slidingWindowBackgroundColor", "SwitchView-LE7IsS0", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FFFJJJJFJLandroidx/compose/runtime/Composer;III)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SwitchViewKt {
    static final Unit SwitchView_LE7IsS0$lambda$2(List list, String str, Function1 function1, Modifier modifier, float f, float f2, float f3, long j, long j2, long j3, long j4, float f4, long j5, int i, int i2, int i3, Composer composer, int i4) {
        m10628SwitchViewLE7IsS0(list, str, function1, modifier, f, f2, f3, j, j2, j3, j4, f4, j5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0144  */
    /* JADX WARN: Code duplicated, block: B:104:0x014c  */
    /* JADX WARN: Code duplicated, block: B:105:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154  */
    /* JADX WARN: Code duplicated, block: B:110:0x015c  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0163  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:116:0x016e  */
    /* JADX WARN: Code duplicated, block: B:121:0x017d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0182  */
    /* JADX WARN: Code duplicated, block: B:124:0x018a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0192  */
    /* JADX WARN: Code duplicated, block: B:127:0x0195  */
    /* JADX WARN: Code duplicated, block: B:129:0x019a  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:147:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0208  */
    /* JADX WARN: Code duplicated, block: B:162:0x020c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:165:0x0217  */
    /* JADX WARN: Code duplicated, block: B:166:0x021e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0222  */
    /* JADX WARN: Code duplicated, block: B:169:0x0229  */
    /* JADX WARN: Code duplicated, block: B:172:0x0231  */
    /* JADX WARN: Code duplicated, block: B:176:0x0249  */
    /* JADX WARN: Code duplicated, block: B:179:0x0264  */
    /* JADX WARN: Code duplicated, block: B:180:0x0269  */
    /* JADX WARN: Code duplicated, block: B:183:0x0318  */
    /* JADX WARN: Code duplicated, block: B:186:0x0324  */
    /* JADX WARN: Code duplicated, block: B:187:0x0328  */
    /* JADX WARN: Code duplicated, block: B:190:0x037e  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:194:0x042f  */
    /* JADX WARN: Code duplicated, block: B:197:0x043b  */
    /* JADX WARN: Code duplicated, block: B:198:0x043f  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:208:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:210:0x04de  */
    /* JADX WARN: Code duplicated, block: B:213:0x054a  */
    /* JADX WARN: Code duplicated, block: B:216:0x0556  */
    /* JADX WARN: Code duplicated, block: B:217:0x055a  */
    /* JADX WARN: Code duplicated, block: B:220:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:221:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:225:0x0664  */
    /* JADX WARN: Code duplicated, block: B:227:0x067b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0696  */
    /* JADX WARN: Code duplicated, block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0135  */
    /* JADX INFO: renamed from: SwitchView-LE7IsS0, reason: not valid java name */
    public static final void m10628SwitchViewLE7IsS0(final List<String> items, final String selectedItem, final Function1<? super String, Unit> onItemSelected, Modifier modifier, float f, float f2, float f3, long j, long j2, long j3, long j4, float f4, long j5, Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        float f5;
        int i5;
        int i6;
        float f6;
        int i7;
        int i8;
        float f7;
        int i9;
        int i10;
        int i11;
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
        boolean z;
        Composer composer2;
        final long j6;
        final float f8;
        final long j7;
        final Modifier modifier3;
        final float f9;
        final float f10;
        final float f11;
        final long j8;
        final long j9;
        final long j10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        float fM9424constructorimpl;
        float fM9424constructorimpl2;
        float fM9424constructorimpl3;
        long jM6622getTransparent0d7_KjU;
        long jColor;
        long jM6624getWhite0d7_KjU;
        long jM6624getWhite0d7_KjU2;
        float fM9424constructorimpl4;
        long jM6622getTransparent0d7_KjU2;
        List<String> listTake;
        int iIndexOf;
        float fM9424constructorimpl5;
        State<Dp> stateM1352animateDpAsStateAjpBEmI;
        Composer composer3;
        Function0<ComposeUiNode> constructor;
        float f12;
        String str;
        long j11;
        Function0<ComposeUiNode> constructor2;
        boolean z2;
        boolean zChanged;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor3;
        long j12;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(1855951771);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SwitchView)N(items,selectedItem,onItemSelected,modifier,itemWidth:c#ui.unit.Dp,itemHeight:c#ui.unit.Dp,cornerRadius:c#ui.unit.Dp,backgroundColor:c#ui.graphics.Color,selectedTextColor:c#ui.graphics.Color,unselectedTextColor:c#ui.graphics.Color,borderColor:c#ui.graphics.Color,borderWidth:c#ui.unit.Dp,slidingWindowBackgroundColor:c#ui.graphics.Color)55@2099L152,61@2257L1493:SwitchView.kt#taq6j");
        int i29 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(items) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i29 |= composerStartRestartGroup.changed(selectedItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i29 |= composerStartRestartGroup.changedInstance(onItemSelected) ? 256 : 128;
        }
        int i30 = i3 & 8;
        if (i30 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i29 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f5 = f;
                    if (composerStartRestartGroup.changed(f5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i29 |= i5;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f6 = f2;
                } else {
                    f6 = f2;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(f6)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i29 |= i7;
                    }
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i29 |= 1572864;
                    f7 = f3;
                } else {
                    f7 = f3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(f7)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i29 |= i9;
                    }
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i29 |= 12582912;
                    i11 = i30;
                } else {
                    i11 = i30;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i29 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i29 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i29 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    i16 = i15;
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(j3)) {
                            i17 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i17 = 268435456;
                        }
                        i29 |= i17;
                    }
                    i18 = i3 & 1024;
                    if (i18 != 0) {
                        i19 = i18;
                        i20 = i2 | 6;
                    } else {
                        i19 = i18;
                        if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changed(j4)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                    }
                    i22 = i3 & 2048;
                    if (i22 != 0) {
                        if ((i2 & 48) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i23 = 32;
                            } else {
                                i23 = 16;
                            }
                            i20 |= i23;
                        }
                        i24 = i20;
                        i25 = i3 & 4096;
                        if (i25 != 0) {
                            i27 = i24 | 384;
                        } else {
                            i26 = i24;
                            if ((i2 & 384) != 0) {
                                if (composerStartRestartGroup.changed(j5)) {
                                    i28 = 256;
                                } else {
                                    i28 = 128;
                                }
                                i26 |= i28;
                            }
                            i27 = i26;
                        }
                        if ((306783379 & i29) == 306783378 || (i27 & 147) != 146) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            j6 = j2;
                            f8 = f4;
                            j7 = j5;
                            modifier3 = modifier2;
                            f9 = f5;
                            f10 = f6;
                            f11 = f7;
                            j8 = j;
                            j9 = j3;
                            j10 = j4;
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i4 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                            } else {
                                fM9424constructorimpl = f5;
                            }
                            if (i6 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                            } else {
                                fM9424constructorimpl2 = f6;
                            }
                            if (i8 != 0) {
                                fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                            } else {
                                fM9424constructorimpl3 = f7;
                            }
                            if (i10 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j;
                            }
                            if (i13 != 0) {
                                jColor = ColorKt.Color(4294961979L);
                            } else {
                                jColor = j2;
                            }
                            if (i16 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j3;
                            }
                            if (i19 != 0) {
                                jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU2 = j4;
                            }
                            if (i22 != 0) {
                                fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                            } else {
                                fM9424constructorimpl4 = f4;
                            }
                            if (i25 != 0) {
                                jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU2 = j5;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                            }
                            listTake = CollectionsKt.take(items, 2);
                            iIndexOf = listTake.indexOf(selectedItem);
                            if (iIndexOf < 0) {
                                iIndexOf = 0;
                            }
                            float fM9424constructorimpl6 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                            if (listTake.isEmpty()) {
                                fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                            }
                            stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                            composer3 = composerStartRestartGroup;
                            long j13 = jM6622getTransparent0d7_KjU;
                            Modifier modifierM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl6), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j13, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                            Alignment center = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            Modifier modifier4 = companion;
                            f12 = fM9424constructorimpl2;
                            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                            if (!listTake.isEmpty()) {
                                composer3.startReplaceGroup(-1091635286);
                                ComposerKt.sourceInformation(composer3, "71@2637L395");
                                long j14 = jM6622getTransparent0d7_KjU2;
                                j11 = j14;
                                BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j14, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                                composer3.endReplaceGroup();
                            } else {
                                j11 = jM6622getTransparent0d7_KjU2;
                                composer3.startReplaceGroup(-1091232627);
                                composer3.endReplaceGroup();
                            }
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                            composer3.startReplaceGroup(-1737177735);
                            ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                            for (final String str2 : listTake) {
                                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                                if ((i29 & 896) == 256) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                zChanged = z2 | composer3.changed(str2);
                                objRememberedValue = composer3.rememberedValue();
                                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
                                Alignment center2 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int i31 = i29;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor3);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                                if (Intrinsics.areEqual(str2, selectedItem)) {
                                    j12 = jColor;
                                } else {
                                    j12 = jM6624getWhite0d7_KjU;
                                }
                                Composer composer4 = composer3;
                                TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 1597440, 0, 262058);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer3 = composer4;
                                i29 = i31;
                                f12 = f12;
                                jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                                str = str;
                            }
                            composer2 = composer3;
                            long j15 = jM6624getWhite0d7_KjU2;
                            float f13 = f12;
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f9 = fM9424constructorimpl;
                            f8 = fM9424constructorimpl4;
                            f11 = fM9424constructorimpl3;
                            j6 = jColor;
                            j9 = jM6624getWhite0d7_KjU;
                            j8 = j13;
                            modifier3 = modifier4;
                            j7 = j11;
                            f10 = f13;
                            j10 = j15;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i24 = i20;
                    i25 = i3 & 4096;
                    if (i25 != 0) {
                        i27 = i24 | 384;
                    } else {
                        i26 = i24;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changed(j5)) {
                                i28 = 256;
                            } else {
                                i28 = 128;
                            }
                            i26 |= i28;
                        }
                        i27 = i26;
                    }
                    if ((306783379 & i29) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j6 = j2;
                        f8 = f4;
                        j7 = j5;
                        modifier3 = modifier2;
                        f9 = f5;
                        f10 = f6;
                        f11 = f7;
                        j8 = j;
                        j9 = j3;
                        j10 = j4;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                        } else {
                            fM9424constructorimpl = f5;
                        }
                        if (i6 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                        } else {
                            fM9424constructorimpl2 = f6;
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                        } else {
                            fM9424constructorimpl3 = f7;
                        }
                        if (i10 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j;
                        }
                        if (i13 != 0) {
                            jColor = ColorKt.Color(4294961979L);
                        } else {
                            jColor = j2;
                        }
                        if (i16 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j3;
                        }
                        if (i19 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if (i22 != 0) {
                            fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                        } else {
                            fM9424constructorimpl4 = f4;
                        }
                        if (i25 != 0) {
                            jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU2 = j5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                        }
                        listTake = CollectionsKt.take(items, 2);
                        iIndexOf = listTake.indexOf(selectedItem);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        float fM9424constructorimpl7 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                        if (listTake.isEmpty()) {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                        }
                        stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                        composer3 = composerStartRestartGroup;
                        long j16 = jM6622getTransparent0d7_KjU;
                        Modifier modifierM1466borderxT4_qwU2 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl7), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j16, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                        Alignment center3 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier5 = companion;
                        f12 = fM9424constructorimpl2;
                        str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                        if (!listTake.isEmpty()) {
                            composer3.startReplaceGroup(-1091635286);
                            ComposerKt.sourceInformation(composer3, "71@2637L395");
                            long j17 = jM6622getTransparent0d7_KjU2;
                            j11 = j17;
                            BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j17, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                            composer3.endReplaceGroup();
                        } else {
                            j11 = jM6622getTransparent0d7_KjU2;
                            composer3.startReplaceGroup(-1091232627);
                            composer3.endReplaceGroup();
                        }
                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                        composer3.startReplaceGroup(-1737177735);
                        ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                        while (r0.hasNext()) {
                            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                            if ((i29 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zChanged = z2 | composer3.changed(str2);
                            objRememberedValue = composer3.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM1490clickableoSLSa3U$default2 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default2, false, null, null, null, (Function0) objRememberedValue, 15, null);
                            Alignment center4 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default2);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int i32 = i29;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor3);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                            if (Intrinsics.areEqual(str2, selectedItem)) {
                                j12 = jColor;
                            } else {
                                j12 = jM6624getWhite0d7_KjU;
                            }
                            Composer composer5 = composer3;
                            TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer5, 1597440, 0, 262058);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            composer3 = composer5;
                            i29 = i32;
                            f12 = f12;
                            jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                            str = str;
                        }
                        composer2 = composer3;
                        long j18 = jM6624getWhite0d7_KjU2;
                        float f14 = f12;
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f9 = fM9424constructorimpl;
                        f8 = fM9424constructorimpl4;
                        f11 = fM9424constructorimpl3;
                        j6 = jColor;
                        j9 = jM6624getWhite0d7_KjU;
                        j8 = j16;
                        modifier3 = modifier5;
                        j7 = j11;
                        f10 = f14;
                        j10 = j18;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i29 |= 805306368;
                i16 = i15;
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i18;
                    i20 = i2 | 6;
                } else {
                    i19 = i18;
                    if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                }
                i22 = i3 & 2048;
                if (i22 != 0) {
                    if ((i2 & 48) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i23 = 32;
                        } else {
                            i23 = 16;
                        }
                        i20 |= i23;
                    }
                    i24 = i20;
                    i25 = i3 & 4096;
                    if (i25 != 0) {
                        i27 = i24 | 384;
                    } else {
                        i26 = i24;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changed(j5)) {
                                i28 = 256;
                            } else {
                                i28 = 128;
                            }
                            i26 |= i28;
                        }
                        i27 = i26;
                    }
                    if ((306783379 & i29) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j6 = j2;
                        f8 = f4;
                        j7 = j5;
                        modifier3 = modifier2;
                        f9 = f5;
                        f10 = f6;
                        f11 = f7;
                        j8 = j;
                        j9 = j3;
                        j10 = j4;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                        } else {
                            fM9424constructorimpl = f5;
                        }
                        if (i6 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                        } else {
                            fM9424constructorimpl2 = f6;
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                        } else {
                            fM9424constructorimpl3 = f7;
                        }
                        if (i10 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j;
                        }
                        if (i13 != 0) {
                            jColor = ColorKt.Color(4294961979L);
                        } else {
                            jColor = j2;
                        }
                        if (i16 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j3;
                        }
                        if (i19 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if (i22 != 0) {
                            fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                        } else {
                            fM9424constructorimpl4 = f4;
                        }
                        if (i25 != 0) {
                            jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU2 = j5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                        }
                        listTake = CollectionsKt.take(items, 2);
                        iIndexOf = listTake.indexOf(selectedItem);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        float fM9424constructorimpl8 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                        if (listTake.isEmpty()) {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                        }
                        stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                        composer3 = composerStartRestartGroup;
                        long j19 = jM6622getTransparent0d7_KjU;
                        Modifier modifierM1466borderxT4_qwU3 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl8), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j19, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                        Alignment center5 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier6 = companion;
                        f12 = fM9424constructorimpl2;
                        str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                        if (!listTake.isEmpty()) {
                            composer3.startReplaceGroup(-1091635286);
                            ComposerKt.sourceInformation(composer3, "71@2637L395");
                            long j110 = jM6622getTransparent0d7_KjU2;
                            j11 = j110;
                            BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j110, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                            composer3.endReplaceGroup();
                        } else {
                            j11 = jM6622getTransparent0d7_KjU2;
                            composer3.startReplaceGroup(-1091232627);
                            composer3.endReplaceGroup();
                        }
                        Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default3);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                        composer3.startReplaceGroup(-1737177735);
                        ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                        while (r0.hasNext()) {
                            Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                            if ((i29 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zChanged = z2 | composer3.changed(str2);
                            objRememberedValue = composer3.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM1490clickableoSLSa3U$default3 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default3, false, null, null, null, (Function0) objRememberedValue, 15, null);
                            Alignment center6 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default3);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int i33 = i29;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor3);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                            if (Intrinsics.areEqual(str2, selectedItem)) {
                                j12 = jColor;
                            } else {
                                j12 = jM6624getWhite0d7_KjU;
                            }
                            Composer composer6 = composer3;
                            TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer6, 1597440, 0, 262058);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            composer6.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            composer3 = composer6;
                            i29 = i33;
                            f12 = f12;
                            jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                            str = str;
                        }
                        composer2 = composer3;
                        long j111 = jM6624getWhite0d7_KjU2;
                        float f15 = f12;
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f9 = fM9424constructorimpl;
                        f8 = fM9424constructorimpl4;
                        f11 = fM9424constructorimpl3;
                        j6 = jColor;
                        j9 = jM6624getWhite0d7_KjU;
                        j8 = j19;
                        modifier3 = modifier6;
                        j7 = j11;
                        f10 = f15;
                        j10 = j111;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl9 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j112 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU4 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl9), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j112, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center7 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier7 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j113 = jM6622getTransparent0d7_KjU2;
                        j11 = j113;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j113, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default4 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default4, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center8 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center8, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap12 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i34 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer7 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer7, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        composer3 = composer7;
                        i29 = i34;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j114 = jM6624getWhite0d7_KjU2;
                    float f16 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j112;
                    modifier3 = modifier7;
                    j7 = j11;
                    f10 = f16;
                    j10 = j114;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i29 |= 24576;
            f5 = f;
            i6 = i3 & 32;
            if (i6 != 0) {
                i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f6 = f2;
            } else {
                f6 = f2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(f6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i29 |= i7;
                }
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                i29 |= 1572864;
                f7 = f3;
            } else {
                f7 = f3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f7)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i29 |= i9;
                }
            }
            i10 = i3 & 128;
            if (i10 != 0) {
                i29 |= 12582912;
                i11 = i30;
            } else {
                i11 = i30;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i29 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i29 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i29 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i16 = i15;
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i17 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i17 = 268435456;
                    }
                    i29 |= i17;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i18;
                    i20 = i2 | 6;
                } else {
                    i19 = i18;
                    if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                }
                i22 = i3 & 2048;
                if (i22 != 0) {
                    if ((i2 & 48) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i23 = 32;
                        } else {
                            i23 = 16;
                        }
                        i20 |= i23;
                    }
                    i24 = i20;
                    i25 = i3 & 4096;
                    if (i25 != 0) {
                        i27 = i24 | 384;
                    } else {
                        i26 = i24;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changed(j5)) {
                                i28 = 256;
                            } else {
                                i28 = 128;
                            }
                            i26 |= i28;
                        }
                        i27 = i26;
                    }
                    if ((306783379 & i29) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j6 = j2;
                        f8 = f4;
                        j7 = j5;
                        modifier3 = modifier2;
                        f9 = f5;
                        f10 = f6;
                        f11 = f7;
                        j8 = j;
                        j9 = j3;
                        j10 = j4;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                        } else {
                            fM9424constructorimpl = f5;
                        }
                        if (i6 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                        } else {
                            fM9424constructorimpl2 = f6;
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                        } else {
                            fM9424constructorimpl3 = f7;
                        }
                        if (i10 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j;
                        }
                        if (i13 != 0) {
                            jColor = ColorKt.Color(4294961979L);
                        } else {
                            jColor = j2;
                        }
                        if (i16 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j3;
                        }
                        if (i19 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if (i22 != 0) {
                            fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                        } else {
                            fM9424constructorimpl4 = f4;
                        }
                        if (i25 != 0) {
                            jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU2 = j5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                        }
                        listTake = CollectionsKt.take(items, 2);
                        iIndexOf = listTake.indexOf(selectedItem);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        float fM9424constructorimpl10 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                        if (listTake.isEmpty()) {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                        }
                        stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                        composer3 = composerStartRestartGroup;
                        long j115 = jM6622getTransparent0d7_KjU;
                        Modifier modifierM1466borderxT4_qwU5 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl10), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j115, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                        Alignment center9 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center9, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap13 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier8 = companion;
                        f12 = fM9424constructorimpl2;
                        str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                        if (!listTake.isEmpty()) {
                            composer3.startReplaceGroup(-1091635286);
                            ComposerKt.sourceInformation(composer3, "71@2637L395");
                            long j116 = jM6622getTransparent0d7_KjU2;
                            j11 = j116;
                            BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j116, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                            composer3.endReplaceGroup();
                        } else {
                            j11 = jM6622getTransparent0d7_KjU2;
                            composer3.startReplaceGroup(-1091232627);
                            composer3.endReplaceGroup();
                        }
                        Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap14 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                        composer3.startReplaceGroup(-1737177735);
                        ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                        while (r0.hasNext()) {
                            Modifier modifierFillMaxHeight$default5 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                            if ((i29 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zChanged = z2 | composer3.changed(str2);
                            objRememberedValue = composer3.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM1490clickableoSLSa3U$default5 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default5, false, null, null, null, (Function0) objRememberedValue, 15, null);
                            Alignment center10 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(center10, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default5);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int i35 = i29;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor3);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                            if (Intrinsics.areEqual(str2, selectedItem)) {
                                j12 = jColor;
                            } else {
                                j12 = jM6624getWhite0d7_KjU;
                            }
                            Composer composer8 = composer3;
                            TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer8, 1597440, 0, 262058);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            composer8.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            composer3 = composer8;
                            i29 = i35;
                            f12 = f12;
                            jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                            str = str;
                        }
                        composer2 = composer3;
                        long j117 = jM6624getWhite0d7_KjU2;
                        float f17 = f12;
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f9 = fM9424constructorimpl;
                        f8 = fM9424constructorimpl4;
                        f11 = fM9424constructorimpl3;
                        j6 = jColor;
                        j9 = jM6624getWhite0d7_KjU;
                        j8 = j115;
                        modifier3 = modifier8;
                        j7 = j11;
                        f10 = f17;
                        j10 = j117;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl11 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j118 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU6 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl11), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j118, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center11 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center11, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap16 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier9 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j119 = jM6622getTransparent0d7_KjU2;
                        j11 = j119;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j119, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap17 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default6);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default6 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default6 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default6, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center12 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center12, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap18 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default6);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i36 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl18 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer9 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer9, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        composer9.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        composer3 = composer9;
                        i29 = i36;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j1110 = jM6624getWhite0d7_KjU2;
                    float f18 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j118;
                    modifier3 = modifier9;
                    j7 = j11;
                    f10 = f18;
                    j10 = j1110;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i29 |= 805306368;
            i16 = i15;
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i18;
                i20 = i2 | 6;
            } else {
                i19 = i18;
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
            }
            i22 = i3 & 2048;
            if (i22 != 0) {
                if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl12 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j1111 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU7 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl12), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1111, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center13 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(center13, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap19 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier10 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j1112 = jM6622getTransparent0d7_KjU2;
                        j11 = j1112;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1112, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap110 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default7);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl110 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl110, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default7 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default7 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default7, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center14 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(center14, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default7);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i37 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer10 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer10, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        composer10.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        composer3 = composer10;
                        i29 = i37;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j1113 = jM6624getWhite0d7_KjU2;
                    float f19 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j1111;
                    modifier3 = modifier10;
                    j7 = j11;
                    f10 = f19;
                    j10 = j1113;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i24 = i20;
            i25 = i3 & 4096;
            if (i25 != 0) {
                i27 = i24 | 384;
            } else {
                i26 = i24;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changed(j5)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i27 = i26;
            }
            if ((306783379 & i29) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j6 = j2;
                f8 = f4;
                j7 = j5;
                modifier3 = modifier2;
                f9 = f5;
                f10 = f6;
                f11 = f7;
                j8 = j;
                j9 = j3;
                j10 = j4;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                } else {
                    fM9424constructorimpl = f5;
                }
                if (i6 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                } else {
                    fM9424constructorimpl2 = f6;
                }
                if (i8 != 0) {
                    fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                } else {
                    fM9424constructorimpl3 = f7;
                }
                if (i10 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j;
                }
                if (i13 != 0) {
                    jColor = ColorKt.Color(4294961979L);
                } else {
                    jColor = j2;
                }
                if (i16 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if (i22 != 0) {
                    fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                } else {
                    fM9424constructorimpl4 = f4;
                }
                if (i25 != 0) {
                    jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU2 = j5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                }
                listTake = CollectionsKt.take(items, 2);
                iIndexOf = listTake.indexOf(selectedItem);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                float fM9424constructorimpl13 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                if (listTake.isEmpty()) {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                composer3 = composerStartRestartGroup;
                long j1114 = jM6622getTransparent0d7_KjU;
                Modifier modifierM1466borderxT4_qwU8 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl13), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1114, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                Alignment center15 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center15, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap112 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier11 = companion;
                f12 = fM9424constructorimpl2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl112 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl112, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                if (!listTake.isEmpty()) {
                    composer3.startReplaceGroup(-1091635286);
                    ComposerKt.sourceInformation(composer3, "71@2637L395");
                    long j1115 = jM6622getTransparent0d7_KjU2;
                    j11 = j1115;
                    BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1115, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                    composer3.endReplaceGroup();
                } else {
                    j11 = jM6622getTransparent0d7_KjU2;
                    composer3.startReplaceGroup(-1091232627);
                    composer3.endReplaceGroup();
                }
                Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap113 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                composer3.startReplaceGroup(-1737177735);
                ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                while (r0.hasNext()) {
                    Modifier modifierFillMaxHeight$default8 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                    if ((i29 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composer3.changed(str2);
                    objRememberedValue = composer3.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM1490clickableoSLSa3U$default8 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default8, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    Alignment center16 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center16, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap114 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default8);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i38 = i29;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl114 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl114, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                    if (Intrinsics.areEqual(str2, selectedItem)) {
                        j12 = jColor;
                    } else {
                        j12 = jM6624getWhite0d7_KjU;
                    }
                    Composer composer11 = composer3;
                    TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer11, 1597440, 0, 262058);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    composer11.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    composer3 = composer11;
                    i29 = i38;
                    f12 = f12;
                    jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                    str = str;
                }
                composer2 = composer3;
                long j1116 = jM6624getWhite0d7_KjU2;
                float f110 = f12;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = fM9424constructorimpl;
                f8 = fM9424constructorimpl4;
                f11 = fM9424constructorimpl3;
                j6 = jColor;
                j9 = jM6624getWhite0d7_KjU;
                j8 = j1114;
                modifier3 = modifier11;
                j7 = j11;
                f10 = f110;
                j10 = j1116;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i29 |= 3072;
        modifier2 = modifier;
        i4 = i3 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                f5 = f;
                if (composerStartRestartGroup.changed(f5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i29 |= i5;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f6 = f2;
            } else {
                f6 = f2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(f6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i29 |= i7;
                }
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                i29 |= 1572864;
                f7 = f3;
            } else {
                f7 = f3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f7)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i29 |= i9;
                }
            }
            i10 = i3 & 128;
            if (i10 != 0) {
                i29 |= 12582912;
                i11 = i30;
            } else {
                i11 = i30;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i29 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i29 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i29 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i16 = i15;
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i17 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i17 = 268435456;
                    }
                    i29 |= i17;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i18;
                    i20 = i2 | 6;
                } else {
                    i19 = i18;
                    if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                }
                i22 = i3 & 2048;
                if (i22 != 0) {
                    if ((i2 & 48) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i23 = 32;
                        } else {
                            i23 = 16;
                        }
                        i20 |= i23;
                    }
                    i24 = i20;
                    i25 = i3 & 4096;
                    if (i25 != 0) {
                        i27 = i24 | 384;
                    } else {
                        i26 = i24;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changed(j5)) {
                                i28 = 256;
                            } else {
                                i28 = 128;
                            }
                            i26 |= i28;
                        }
                        i27 = i26;
                    }
                    if ((306783379 & i29) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j6 = j2;
                        f8 = f4;
                        j7 = j5;
                        modifier3 = modifier2;
                        f9 = f5;
                        f10 = f6;
                        f11 = f7;
                        j8 = j;
                        j9 = j3;
                        j10 = j4;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                        } else {
                            fM9424constructorimpl = f5;
                        }
                        if (i6 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                        } else {
                            fM9424constructorimpl2 = f6;
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                        } else {
                            fM9424constructorimpl3 = f7;
                        }
                        if (i10 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j;
                        }
                        if (i13 != 0) {
                            jColor = ColorKt.Color(4294961979L);
                        } else {
                            jColor = j2;
                        }
                        if (i16 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j3;
                        }
                        if (i19 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if (i22 != 0) {
                            fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                        } else {
                            fM9424constructorimpl4 = f4;
                        }
                        if (i25 != 0) {
                            jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU2 = j5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                        }
                        listTake = CollectionsKt.take(items, 2);
                        iIndexOf = listTake.indexOf(selectedItem);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        float fM9424constructorimpl14 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                        if (listTake.isEmpty()) {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                        }
                        stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                        composer3 = composerStartRestartGroup;
                        long j1117 = jM6622getTransparent0d7_KjU;
                        Modifier modifierM1466borderxT4_qwU9 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl14), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1117, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                        Alignment center17 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(center17, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap115 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier12 = companion;
                        f12 = fM9424constructorimpl2;
                        str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl115 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl115, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl115, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl115, Integer.valueOf(iHashCode115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl115, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                        if (!listTake.isEmpty()) {
                            composer3.startReplaceGroup(-1091635286);
                            ComposerKt.sourceInformation(composer3, "71@2637L395");
                            long j1118 = jM6622getTransparent0d7_KjU2;
                            j11 = j1118;
                            BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j1118, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                            composer3.endReplaceGroup();
                        } else {
                            j11 = jM6622getTransparent0d7_KjU2;
                            composer3.startReplaceGroup(-1091232627);
                            composer3.endReplaceGroup();
                        }
                        Modifier modifierFillMaxSize$default9 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap116 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default9);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl116 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl116, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl116, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl116, Integer.valueOf(iHashCode116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl116, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                        composer3.startReplaceGroup(-1737177735);
                        ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                        while (r0.hasNext()) {
                            Modifier modifierFillMaxHeight$default9 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                            if ((i29 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zChanged = z2 | composer3.changed(str2);
                            objRememberedValue = composer3.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM1490clickableoSLSa3U$default9 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default9, false, null, null, null, (Function0) objRememberedValue, 15, null);
                            Alignment center18 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(center18, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap117 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default9);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int i39 = i29;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor3);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl117 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl117, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl117, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl117, Integer.valueOf(iHashCode117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl117, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                            if (Intrinsics.areEqual(str2, selectedItem)) {
                                j12 = jColor;
                            } else {
                                j12 = jM6624getWhite0d7_KjU;
                            }
                            Composer composer12 = composer3;
                            TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer12, 1597440, 0, 262058);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            composer3 = composer12;
                            i29 = i39;
                            f12 = f12;
                            jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                            str = str;
                        }
                        composer2 = composer3;
                        long j1119 = jM6624getWhite0d7_KjU2;
                        float f111 = f12;
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f9 = fM9424constructorimpl;
                        f8 = fM9424constructorimpl4;
                        f11 = fM9424constructorimpl3;
                        j6 = jColor;
                        j9 = jM6624getWhite0d7_KjU;
                        j8 = j1117;
                        modifier3 = modifier12;
                        j7 = j11;
                        f10 = f111;
                        j10 = j1119;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl15 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j11110 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU10 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl15), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11110, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center19 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(center19, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap118 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier13 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl118 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl118, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl118, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl118, Integer.valueOf(iHashCode118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl118, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j11111 = jM6622getTransparent0d7_KjU2;
                        j11 = j11111;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11111, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default10 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap119 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl119 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl119, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl119, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl119, Integer.valueOf(iHashCode119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl119, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default10 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default10 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default10, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center110 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(center110, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1110 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default10);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i310 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl1110 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1110, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1110, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1110, Integer.valueOf(iHashCode1110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1110, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer13 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer13, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        composer13.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        composer3 = composer13;
                        i29 = i310;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j11112 = jM6624getWhite0d7_KjU2;
                    float f112 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j11110;
                    modifier3 = modifier13;
                    j7 = j11;
                    f10 = f112;
                    j10 = j11112;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i29 |= 805306368;
            i16 = i15;
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i18;
                i20 = i2 | 6;
            } else {
                i19 = i18;
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
            }
            i22 = i3 & 2048;
            if (i22 != 0) {
                if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl16 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j11113 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU11 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl16), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11113, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center111 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(center111, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier14 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl1111 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1111, measurePolicyMaybeCachedBoxMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111, Integer.valueOf(iHashCode1111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j11114 = jM6622getTransparent0d7_KjU2;
                        j11 = j11114;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11114, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default11 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default11);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl1112 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1112, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1112, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1112, Integer.valueOf(iHashCode1112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1112, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default11 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default11 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default11, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center112 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy112 = BoxKt.maybeCachedBoxMeasurePolicy(center112, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1113 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default11);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i311 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl1113 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1113, measurePolicyMaybeCachedBoxMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1113, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1113, Integer.valueOf(iHashCode1113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1113, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer14 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer14, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer14);
                        ComposerKt.sourceInformationMarkerEnd(composer14);
                        composer14.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer14);
                        ComposerKt.sourceInformationMarkerEnd(composer14);
                        ComposerKt.sourceInformationMarkerEnd(composer14);
                        composer3 = composer14;
                        i29 = i311;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j11115 = jM6624getWhite0d7_KjU2;
                    float f113 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j11113;
                    modifier3 = modifier14;
                    j7 = j11;
                    f10 = f113;
                    j10 = j11115;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i24 = i20;
            i25 = i3 & 4096;
            if (i25 != 0) {
                i27 = i24 | 384;
            } else {
                i26 = i24;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changed(j5)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i27 = i26;
            }
            if ((306783379 & i29) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j6 = j2;
                f8 = f4;
                j7 = j5;
                modifier3 = modifier2;
                f9 = f5;
                f10 = f6;
                f11 = f7;
                j8 = j;
                j9 = j3;
                j10 = j4;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                } else {
                    fM9424constructorimpl = f5;
                }
                if (i6 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                } else {
                    fM9424constructorimpl2 = f6;
                }
                if (i8 != 0) {
                    fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                } else {
                    fM9424constructorimpl3 = f7;
                }
                if (i10 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j;
                }
                if (i13 != 0) {
                    jColor = ColorKt.Color(4294961979L);
                } else {
                    jColor = j2;
                }
                if (i16 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if (i22 != 0) {
                    fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                } else {
                    fM9424constructorimpl4 = f4;
                }
                if (i25 != 0) {
                    jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU2 = j5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                }
                listTake = CollectionsKt.take(items, 2);
                iIndexOf = listTake.indexOf(selectedItem);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                float fM9424constructorimpl17 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                if (listTake.isEmpty()) {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                composer3 = composerStartRestartGroup;
                long j11116 = jM6622getTransparent0d7_KjU;
                Modifier modifierM1466borderxT4_qwU12 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl17), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11116, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                Alignment center113 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy113 = BoxKt.maybeCachedBoxMeasurePolicy(center113, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1114 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier15 = companion;
                f12 = fM9424constructorimpl2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl1114 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl1114, measurePolicyMaybeCachedBoxMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1114, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1114, Integer.valueOf(iHashCode1114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1114, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                if (!listTake.isEmpty()) {
                    composer3.startReplaceGroup(-1091635286);
                    ComposerKt.sourceInformation(composer3, "71@2637L395");
                    long j11117 = jM6622getTransparent0d7_KjU2;
                    j11 = j11117;
                    BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11117, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                    composer3.endReplaceGroup();
                } else {
                    j11 = jM6622getTransparent0d7_KjU2;
                    composer3.startReplaceGroup(-1091232627);
                    composer3.endReplaceGroup();
                }
                Modifier modifierFillMaxSize$default12 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1115 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default12);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl1115 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl1115, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1115, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1115, Integer.valueOf(iHashCode1115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1115, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                composer3.startReplaceGroup(-1737177735);
                ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                while (r0.hasNext()) {
                    Modifier modifierFillMaxHeight$default12 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                    if ((i29 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composer3.changed(str2);
                    objRememberedValue = composer3.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM1490clickableoSLSa3U$default12 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default12, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    Alignment center114 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy114 = BoxKt.maybeCachedBoxMeasurePolicy(center114, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1116 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i312 = i29;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl1116 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1116, measurePolicyMaybeCachedBoxMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1116, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1116, Integer.valueOf(iHashCode1116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1116, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                    if (Intrinsics.areEqual(str2, selectedItem)) {
                        j12 = jColor;
                    } else {
                        j12 = jM6624getWhite0d7_KjU;
                    }
                    Composer composer15 = composer3;
                    TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer15, 1597440, 0, 262058);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    composer15.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    composer3 = composer15;
                    i29 = i312;
                    f12 = f12;
                    jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                    str = str;
                }
                composer2 = composer3;
                long j11118 = jM6624getWhite0d7_KjU2;
                float f114 = f12;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = fM9424constructorimpl;
                f8 = fM9424constructorimpl4;
                f11 = fM9424constructorimpl3;
                j6 = jColor;
                j9 = jM6624getWhite0d7_KjU;
                j8 = j11116;
                modifier3 = modifier15;
                j7 = j11;
                f10 = f114;
                j10 = j11118;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i29 |= 24576;
        f5 = f;
        i6 = i3 & 32;
        if (i6 != 0) {
            i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            f6 = f2;
        } else {
            f6 = f2;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(f6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i29 |= i7;
            }
        }
        i8 = i3 & 64;
        if (i8 != 0) {
            i29 |= 1572864;
            f7 = f3;
        } else {
            f7 = f3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f7)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i29 |= i9;
            }
        }
        i10 = i3 & 128;
        if (i10 != 0) {
            i29 |= 12582912;
            i11 = i30;
        } else {
            i11 = i30;
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i29 |= i12;
            }
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i29 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(j2)) {
                i14 = 67108864;
            } else {
                i14 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i29 |= i14;
        }
        i15 = i3 & 512;
        if (i15 != 0) {
            i16 = i15;
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(j3)) {
                    i17 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i17 = 268435456;
                }
                i29 |= i17;
            }
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i18;
                i20 = i2 | 6;
            } else {
                i19 = i18;
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
            }
            i22 = i3 & 2048;
            if (i22 != 0) {
                if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i3 & 4096;
                if (i25 != 0) {
                    i27 = i24 | 384;
                } else {
                    i26 = i24;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changed(j5)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i27 = i26;
                }
                if ((306783379 & i29) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j6 = j2;
                    f8 = f4;
                    j7 = j5;
                    modifier3 = modifier2;
                    f9 = f5;
                    f10 = f6;
                    f11 = f7;
                    j8 = j;
                    j9 = j3;
                    j10 = j4;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                    } else {
                        fM9424constructorimpl = f5;
                    }
                    if (i6 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    } else {
                        fM9424constructorimpl2 = f6;
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                    } else {
                        fM9424constructorimpl3 = f7;
                    }
                    if (i10 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j;
                    }
                    if (i13 != 0) {
                        jColor = ColorKt.Color(4294961979L);
                    } else {
                        jColor = j2;
                    }
                    if (i16 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if (i22 != 0) {
                        fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                    } else {
                        fM9424constructorimpl4 = f4;
                    }
                    if (i25 != 0) {
                        jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU2 = j5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                    }
                    listTake = CollectionsKt.take(items, 2);
                    iIndexOf = listTake.indexOf(selectedItem);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    float fM9424constructorimpl18 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                    if (listTake.isEmpty()) {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                    composer3 = composerStartRestartGroup;
                    long j11119 = jM6622getTransparent0d7_KjU;
                    Modifier modifierM1466borderxT4_qwU13 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl18), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j11119, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                    Alignment center115 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy115 = BoxKt.maybeCachedBoxMeasurePolicy(center115, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1117 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier16 = companion;
                    f12 = fM9424constructorimpl2;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl1117 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1117, measurePolicyMaybeCachedBoxMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1117, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1117, Integer.valueOf(iHashCode1117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1117, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                    if (!listTake.isEmpty()) {
                        composer3.startReplaceGroup(-1091635286);
                        ComposerKt.sourceInformation(composer3, "71@2637L395");
                        long j111110 = jM6622getTransparent0d7_KjU2;
                        j11 = j111110;
                        BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111110, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                        composer3.endReplaceGroup();
                    } else {
                        j11 = jM6622getTransparent0d7_KjU2;
                        composer3.startReplaceGroup(-1091232627);
                        composer3.endReplaceGroup();
                    }
                    Modifier modifierFillMaxSize$default13 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1118 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default13);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl1118 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1118, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1118, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1118, Integer.valueOf(iHashCode1118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1118, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                    composer3.startReplaceGroup(-1737177735);
                    ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                    while (r0.hasNext()) {
                        Modifier modifierFillMaxHeight$default13 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                        if ((i29 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composer3.changed(str2);
                        objRememberedValue = composer3.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM1490clickableoSLSa3U$default13 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default13, false, null, null, null, (Function0) objRememberedValue, 15, null);
                        Alignment center116 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy116 = BoxKt.maybeCachedBoxMeasurePolicy(center116, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1119 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default13);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i313 = i29;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl1119 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1119, measurePolicyMaybeCachedBoxMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1119, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1119, Integer.valueOf(iHashCode1119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1119, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                        if (Intrinsics.areEqual(str2, selectedItem)) {
                            j12 = jColor;
                        } else {
                            j12 = jM6624getWhite0d7_KjU;
                        }
                        Composer composer16 = composer3;
                        TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer16, 1597440, 0, 262058);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        composer16.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        composer3 = composer16;
                        i29 = i313;
                        f12 = f12;
                        jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                        str = str;
                    }
                    composer2 = composer3;
                    long j111111 = jM6624getWhite0d7_KjU2;
                    float f115 = f12;
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f9 = fM9424constructorimpl;
                    f8 = fM9424constructorimpl4;
                    f11 = fM9424constructorimpl3;
                    j6 = jColor;
                    j9 = jM6624getWhite0d7_KjU;
                    j8 = j11119;
                    modifier3 = modifier16;
                    j7 = j11;
                    f10 = f115;
                    j10 = j111111;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i24 = i20;
            i25 = i3 & 4096;
            if (i25 != 0) {
                i27 = i24 | 384;
            } else {
                i26 = i24;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changed(j5)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i27 = i26;
            }
            if ((306783379 & i29) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j6 = j2;
                f8 = f4;
                j7 = j5;
                modifier3 = modifier2;
                f9 = f5;
                f10 = f6;
                f11 = f7;
                j8 = j;
                j9 = j3;
                j10 = j4;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                } else {
                    fM9424constructorimpl = f5;
                }
                if (i6 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                } else {
                    fM9424constructorimpl2 = f6;
                }
                if (i8 != 0) {
                    fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                } else {
                    fM9424constructorimpl3 = f7;
                }
                if (i10 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j;
                }
                if (i13 != 0) {
                    jColor = ColorKt.Color(4294961979L);
                } else {
                    jColor = j2;
                }
                if (i16 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if (i22 != 0) {
                    fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                } else {
                    fM9424constructorimpl4 = f4;
                }
                if (i25 != 0) {
                    jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU2 = j5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                }
                listTake = CollectionsKt.take(items, 2);
                iIndexOf = listTake.indexOf(selectedItem);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                float fM9424constructorimpl19 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                if (listTake.isEmpty()) {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                composer3 = composerStartRestartGroup;
                long j111112 = jM6622getTransparent0d7_KjU;
                Modifier modifierM1466borderxT4_qwU14 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl19), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111112, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                Alignment center117 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy117 = BoxKt.maybeCachedBoxMeasurePolicy(center117, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11110 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier17 = companion;
                f12 = fM9424constructorimpl2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl11110 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11110, measurePolicyMaybeCachedBoxMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11110, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11110, Integer.valueOf(iHashCode11110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11110, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                if (!listTake.isEmpty()) {
                    composer3.startReplaceGroup(-1091635286);
                    ComposerKt.sourceInformation(composer3, "71@2637L395");
                    long j111113 = jM6622getTransparent0d7_KjU2;
                    j11 = j111113;
                    BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111113, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                    composer3.endReplaceGroup();
                } else {
                    j11 = jM6622getTransparent0d7_KjU2;
                    composer3.startReplaceGroup(-1091232627);
                    composer3.endReplaceGroup();
                }
                Modifier modifierFillMaxSize$default14 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11111 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default14);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl11111 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11111, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11111, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11111, Integer.valueOf(iHashCode11111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11111, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                composer3.startReplaceGroup(-1737177735);
                ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                while (r0.hasNext()) {
                    Modifier modifierFillMaxHeight$default14 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                    if ((i29 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composer3.changed(str2);
                    objRememberedValue = composer3.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM1490clickableoSLSa3U$default14 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default14, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    Alignment center118 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy118 = BoxKt.maybeCachedBoxMeasurePolicy(center118, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i314 = i29;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl11112 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11112, measurePolicyMaybeCachedBoxMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11112, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11112, Integer.valueOf(iHashCode11112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11112, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                    if (Intrinsics.areEqual(str2, selectedItem)) {
                        j12 = jColor;
                    } else {
                        j12 = jM6624getWhite0d7_KjU;
                    }
                    Composer composer17 = composer3;
                    TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer17, 1597440, 0, 262058);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    composer17.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    composer3 = composer17;
                    i29 = i314;
                    f12 = f12;
                    jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                    str = str;
                }
                composer2 = composer3;
                long j111114 = jM6624getWhite0d7_KjU2;
                float f116 = f12;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = fM9424constructorimpl;
                f8 = fM9424constructorimpl4;
                f11 = fM9424constructorimpl3;
                j6 = jColor;
                j9 = jM6624getWhite0d7_KjU;
                j8 = j111112;
                modifier3 = modifier17;
                j7 = j11;
                f10 = f116;
                j10 = j111114;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i29 |= 805306368;
        i16 = i15;
        i18 = i3 & 1024;
        if (i18 != 0) {
            i19 = i18;
            i20 = i2 | 6;
        } else {
            i19 = i18;
            if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(j4)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
        }
        i22 = i3 & 2048;
        if (i22 != 0) {
            if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            i25 = i3 & 4096;
            if (i25 != 0) {
                i27 = i24 | 384;
            } else {
                i26 = i24;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changed(j5)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i27 = i26;
            }
            if ((306783379 & i29) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j6 = j2;
                f8 = f4;
                j7 = j5;
                modifier3 = modifier2;
                f9 = f5;
                f10 = f6;
                f11 = f7;
                j8 = j;
                j9 = j3;
                j10 = j4;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
                } else {
                    fM9424constructorimpl = f5;
                }
                if (i6 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                } else {
                    fM9424constructorimpl2 = f6;
                }
                if (i8 != 0) {
                    fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
                } else {
                    fM9424constructorimpl3 = f7;
                }
                if (i10 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j;
                }
                if (i13 != 0) {
                    jColor = ColorKt.Color(4294961979L);
                } else {
                    jColor = j2;
                }
                if (i16 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if (i22 != 0) {
                    fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
                } else {
                    fM9424constructorimpl4 = f4;
                }
                if (i25 != 0) {
                    jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU2 = j5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
                }
                listTake = CollectionsKt.take(items, 2);
                iIndexOf = listTake.indexOf(selectedItem);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                float fM9424constructorimpl110 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
                if (listTake.isEmpty()) {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
                composer3 = composerStartRestartGroup;
                long j111115 = jM6622getTransparent0d7_KjU;
                Modifier modifierM1466borderxT4_qwU15 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl110), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111115, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
                Alignment center119 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy119 = BoxKt.maybeCachedBoxMeasurePolicy(center119, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11113 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU15);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier18 = companion;
                f12 = fM9424constructorimpl2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl11113 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11113, measurePolicyMaybeCachedBoxMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11113, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11113, Integer.valueOf(iHashCode11113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11113, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
                if (!listTake.isEmpty()) {
                    composer3.startReplaceGroup(-1091635286);
                    ComposerKt.sourceInformation(composer3, "71@2637L395");
                    long j111116 = jM6622getTransparent0d7_KjU2;
                    j11 = j111116;
                    BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111116, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                    composer3.endReplaceGroup();
                } else {
                    j11 = jM6622getTransparent0d7_KjU2;
                    composer3.startReplaceGroup(-1091232627);
                    composer3.endReplaceGroup();
                }
                Modifier modifierFillMaxSize$default15 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11114 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default15);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl11114 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11114, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11114, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11114, Integer.valueOf(iHashCode11114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11114, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
                composer3.startReplaceGroup(-1737177735);
                ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
                while (r0.hasNext()) {
                    Modifier modifierFillMaxHeight$default15 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                    if ((i29 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composer3.changed(str2);
                    objRememberedValue = composer3.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM1490clickableoSLSa3U$default15 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default15, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    Alignment center1110 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1110 = BoxKt.maybeCachedBoxMeasurePolicy(center1110, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11115 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default15);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i315 = i29;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl11115 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11115, measurePolicyMaybeCachedBoxMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11115, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11115, Integer.valueOf(iHashCode11115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11115, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                    if (Intrinsics.areEqual(str2, selectedItem)) {
                        j12 = jColor;
                    } else {
                        j12 = jM6624getWhite0d7_KjU;
                    }
                    Composer composer18 = composer3;
                    TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer18, 1597440, 0, 262058);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    composer18.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    composer3 = composer18;
                    i29 = i315;
                    f12 = f12;
                    jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                    str = str;
                }
                composer2 = composer3;
                long j111117 = jM6624getWhite0d7_KjU2;
                float f117 = f12;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = fM9424constructorimpl;
                f8 = fM9424constructorimpl4;
                f11 = fM9424constructorimpl3;
                j6 = jColor;
                j9 = jM6624getWhite0d7_KjU;
                j8 = j111115;
                modifier3 = modifier18;
                j7 = j11;
                f10 = f117;
                j10 = j111117;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 |= 48;
        i24 = i20;
        i25 = i3 & 4096;
        if (i25 != 0) {
            i27 = i24 | 384;
        } else {
            i26 = i24;
            if ((i2 & 384) != 0) {
                if (composerStartRestartGroup.changed(j5)) {
                    i28 = 256;
                } else {
                    i28 = 128;
                }
                i26 |= i28;
            }
            i27 = i26;
        }
        if ((306783379 & i29) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (composerStartRestartGroup.shouldExecute(z, i29 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            j6 = j2;
            f8 = f4;
            j7 = j5;
            modifier3 = modifier2;
            f9 = f5;
            f10 = f6;
            f11 = f7;
            j8 = j;
            j9 = j3;
            j10 = j4;
        } else {
            if (i11 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(80.0f);
            } else {
                fM9424constructorimpl = f5;
            }
            if (i6 != 0) {
                fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
            } else {
                fM9424constructorimpl2 = f6;
            }
            if (i8 != 0) {
                fM9424constructorimpl3 = Dp.m9424constructorimpl(16.0f);
            } else {
                fM9424constructorimpl3 = f7;
            }
            if (i10 != 0) {
                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
            } else {
                jM6622getTransparent0d7_KjU = j;
            }
            if (i13 != 0) {
                jColor = ColorKt.Color(4294961979L);
            } else {
                jColor = j2;
            }
            if (i16 != 0) {
                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            } else {
                jM6624getWhite0d7_KjU = j3;
            }
            if (i19 != 0) {
                jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
            } else {
                jM6624getWhite0d7_KjU2 = j4;
            }
            if (i22 != 0) {
                fM9424constructorimpl4 = Dp.m9424constructorimpl(1.0f);
            } else {
                fM9424constructorimpl4 = f4;
            }
            if (i25 != 0) {
                jM6622getTransparent0d7_KjU2 = Color.INSTANCE.m6622getTransparent0d7_KjU();
            } else {
                jM6622getTransparent0d7_KjU2 = j5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1855951771, i29, i27, "com.cccis.cccone.app.camera.fusionai.SwitchView (SwitchView.kt:43)");
            }
            listTake = CollectionsKt.take(items, 2);
            iIndexOf = listTake.indexOf(selectedItem);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            float fM9424constructorimpl111 = Dp.m9424constructorimpl(Math.max(listTake.size(), 1) * fM9424constructorimpl);
            if (listTake.isEmpty()) {
                fM9424constructorimpl5 = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl5 = Dp.m9424constructorimpl((iIndexOf - ((listTake.size() - 1) / 2.0f)) * fM9424constructorimpl);
            }
            stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl5, AnimationSpecKt.tween$default(350, 0, null, 6, null), "switch-window-offset", null, composerStartRestartGroup, 432, 8);
            composer3 = composerStartRestartGroup;
            long j111118 = jM6622getTransparent0d7_KjU;
            Modifier modifierM1466borderxT4_qwU16 = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(companion, fM9424constructorimpl111), fM9424constructorimpl2), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111118, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3));
            Alignment center1111 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111 = BoxKt.maybeCachedBoxMeasurePolicy(center1111, false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap11116 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composer3, modifierM1466borderxT4_qwU16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier19 = companion;
            f12 = fM9424constructorimpl2;
            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl11116 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl11116, measurePolicyMaybeCachedBoxMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl11116, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl11116, Integer.valueOf(iHashCode11116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl11116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl11116, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1091643314, "C82@3052L692:SwitchView.kt#taq6j");
            if (!listTake.isEmpty()) {
                composer3.startReplaceGroup(-1091635286);
                ComposerKt.sourceInformation(composer3, "71@2637L395");
                long j111119 = jM6622getTransparent0d7_KjU2;
                j11 = j111119;
                BoxKt.Box(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, stateM1352animateDpAsStateAjpBEmI.getValue().m9438unboximpl(), 0.0f, 2, null), fM9424constructorimpl), 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), j111119, null, 2, null), fM9424constructorimpl4, jM6624getWhite0d7_KjU2, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(fM9424constructorimpl3)), composer3, 0);
                composer3.endReplaceGroup();
            } else {
                j11 = jM6622getTransparent0d7_KjU2;
                composer3.startReplaceGroup(-1091232627);
                composer3.endReplaceGroup();
            }
            Modifier modifierFillMaxSize$default16 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap11117 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default16);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor2);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl11117 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl11117, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl11117, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl11117, Integer.valueOf(iHashCode11117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl11117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl11117, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1982052573, "C:SwitchView.kt#taq6j");
            composer3.startReplaceGroup(-1737177735);
            ComposerKt.sourceInformation(composer3, "*88@3315L24,84@3152L568");
            while (r0.hasNext()) {
                Modifier modifierFillMaxHeight$default16 = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, -688883431, "CC(remember):SwitchView.kt#9igjgp");
                if ((i29 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composer3.changed(str2);
                objRememberedValue = composer3.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SwitchViewKt.SwitchView_LE7IsS0$lambda$1$0$0$0$0(onItemSelected, str2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM1490clickableoSLSa3U$default16 = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxHeight$default16, false, null, null, null, (Function0) objRememberedValue, 15, null);
                Alignment center1112 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1112 = BoxKt.maybeCachedBoxMeasurePolicy(center1112, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11118 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composer3, modifierM1490clickableoSLSa3U$default16);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i316 = i29;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl11118 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11118, measurePolicyMaybeCachedBoxMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11118, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11118, Integer.valueOf(iHashCode11118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11118, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1112 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1281043636, "C91@3438L264:SwitchView.kt#taq6j");
                if (Intrinsics.areEqual(str2, selectedItem)) {
                    j12 = jColor;
                } else {
                    j12 = jM6624getWhite0d7_KjU;
                }
                Composer composer19 = composer3;
                TextKt.m4297TextNvy7gAk(str2, null, j12, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer19, 1597440, 0, 262058);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                composer19.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                composer3 = composer19;
                i29 = i316;
                f12 = f12;
                jM6624getWhite0d7_KjU2 = jM6624getWhite0d7_KjU2;
                str = str;
            }
            composer2 = composer3;
            long j1111110 = jM6624getWhite0d7_KjU2;
            float f118 = f12;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f9 = fM9424constructorimpl;
            f8 = fM9424constructorimpl4;
            f11 = fM9424constructorimpl3;
            j6 = jColor;
            j9 = jM6624getWhite0d7_KjU;
            j8 = j111118;
            modifier3 = modifier19;
            j7 = j11;
            f10 = f118;
            j10 = j1111110;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.SwitchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwitchViewKt.SwitchView_LE7IsS0$lambda$2(items, selectedItem, onItemSelected, modifier3, f9, f10, f11, j8, j6, j9, j10, f8, j7, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchView_LE7IsS0$lambda$1$0$0$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
