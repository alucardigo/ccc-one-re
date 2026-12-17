package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCDefaultButton.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001au\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"CCCDefaultButton", "", "modifier", "Landroidx/compose/ui/Modifier;", "text", "", "enabled", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "shape", "Landroidx/compose/ui/graphics/Shape;", "height", "Landroidx/compose/ui/unit/Dp;", "onClick", "Lkotlin/Function0;", "CCCDefaultButton-A6OwG0Y", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZJJJJLandroidx/compose/ui/graphics/Shape;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CCCDefaultButtonPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCDefaultButtonKt {
    static final Unit CCCDefaultButtonPreview$lambda$1(int i, Composer composer, int i2) {
        CCCDefaultButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit CCCDefaultButton_A6OwG0Y$lambda$1(Modifier modifier, String str, boolean z, long j, long j2, long j3, long j4, Shape shape, float f, Function0 function0, int i, int i2, Composer composer, int i3) {
        m10651CCCDefaultButtonA6OwG0Y(modifier, str, z, j, j2, j3, j4, shape, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:107:0x014c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0178  */
    /* JADX WARN: Code duplicated, block: B:118:0x017d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x018b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0192  */
    /* JADX WARN: Code duplicated, block: B:128:0x0196  */
    /* JADX WARN: Code duplicated, block: B:129:0x019b  */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:145:0x0255  */
    /* JADX WARN: Code duplicated, block: B:147:0x0267  */
    /* JADX WARN: Code duplicated, block: B:150:0x027d  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x010e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0133  */
    /* JADX INFO: renamed from: CCCDefaultButton-A6OwG0Y, reason: not valid java name */
    public static final void m10651CCCDefaultButtonA6OwG0Y(Modifier modifier, final String text, boolean z, long j, long j2, long j3, long j4, Shape shape, float f, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        long j5;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Shape shapeM2352RoundedCornerShape0680j_4;
        int i13;
        int i14;
        boolean z3;
        final Modifier modifier3;
        final boolean z4;
        final long j6;
        final Shape shape2;
        final long j7;
        final long j8;
        final long j9;
        Composer composer2;
        final float f2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        long primaryBlue;
        long jM6624getWhite0d7_KjU;
        long disabledPrimaryBlue;
        long jM6624getWhite0d7_KjU2;
        long j10;
        Shape shape3;
        int i15;
        boolean z5;
        long j11;
        long j12;
        long j13;
        float fM9424constructorimpl;
        int i16;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-391069422);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCDefaultButton)N(modifier,text,enabled,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,disabledContainerColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color,shape,height:c#ui.unit.Dp,onClick)42@1602L227,48@1837L132,37@1441L528:CCCDefaultButton.kt#odpykx");
        int i17 = i2 & 1;
        if (i17 != 0) {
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
            i3 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        int i18 = i2 & 4;
        if (i18 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    j5 = j;
                    if (composerStartRestartGroup.changed(j5)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    i3 |= 24576;
                    i7 = i17;
                } else {
                    i7 = i17;
                    if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                        int i19 = composerStartRestartGroup.changed(shapeM2352RoundedCornerShape0680j_4) ? 8388608 : 4194304;
                        i3 |= i19;
                    } else {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                    }
                    i3 |= i19;
                } else {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i14;
                    }
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(onClick)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = 268435456;
                        }
                        i3 |= i16;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i7 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i18 != 0) {
                                z2 = true;
                            }
                            if (i4 != 0) {
                                primaryBlue = ColorKt.getPrimaryBlue();
                            } else {
                                primaryBlue = j5;
                            }
                            if (i6 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j2;
                            }
                            if (i9 != 0) {
                                disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                            } else {
                                disabledPrimaryBlue = j3;
                            }
                            if (i11 != 0) {
                                jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU2 = j4;
                            }
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                                shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                            }
                            if (i13 != 0) {
                                j10 = jM6624getWhite0d7_KjU2;
                                shape3 = shapeM2352RoundedCornerShape0680j_4;
                                i15 = i3;
                                j13 = primaryBlue;
                                fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                                z5 = z2;
                                j11 = jM6624getWhite0d7_KjU;
                                j12 = disabledPrimaryBlue;
                            } else {
                                j10 = jM6624getWhite0d7_KjU2;
                                shape3 = shapeM2352RoundedCornerShape0680j_4;
                                i15 = i3;
                                z5 = z2;
                                j11 = jM6624getWhite0d7_KjU;
                                j12 = disabledPrimaryBlue;
                                j13 = primaryBlue;
                                fM9424constructorimpl = f;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                            }
                            fM9424constructorimpl = f;
                            companion = modifier2;
                            i15 = i3;
                            z5 = z2;
                            j13 = j5;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            j11 = j2;
                            j12 = j3;
                            j10 = j4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                        }
                        float f3 = fM9424constructorimpl;
                        int i20 = i15;
                        long j14 = j13;
                        long j15 = j11;
                        long j16 = j12;
                        long j17 = j10;
                        boolean z6 = z5;
                        Shape shape4 = shape3;
                        ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z6, shape4, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i20 >> 27) & 14) | 805306368 | (i20 & 896) | ((i20 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        z4 = z6;
                        shape2 = shape4;
                        composer2 = composerStartRestartGroup;
                        f2 = f3;
                        j6 = j14;
                        j7 = j15;
                        j8 = j16;
                        j9 = j17;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        z4 = z2;
                        j6 = j5;
                        shape2 = shapeM2352RoundedCornerShape0680j_4;
                        j7 = j2;
                        j8 = j3;
                        j9 = j4;
                        composer2 = composerStartRestartGroup;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    } else {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                    }
                    float f4 = fM9424constructorimpl;
                    int i21 = i15;
                    long j18 = j13;
                    long j19 = j11;
                    long j110 = j12;
                    long j111 = j10;
                    boolean z7 = z5;
                    Shape shape5 = shape3;
                    ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z7, shape5, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i21 >> 27) & 14) | 805306368 | (i21 & 896) | ((i21 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    z4 = z7;
                    shape2 = shape5;
                    composer2 = composerStartRestartGroup;
                    f2 = f4;
                    j6 = j18;
                    j7 = j19;
                    j8 = j110;
                    j9 = j111;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    j6 = j5;
                    shape2 = shapeM2352RoundedCornerShape0680j_4;
                    j7 = j2;
                    j8 = j3;
                    j9 = j4;
                    composer2 = composerStartRestartGroup;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            j5 = j;
            i6 = i2 & 16;
            if (i6 != 0) {
                i3 |= 24576;
                i7 = i17;
            } else {
                i7 = i17;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(j3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(j4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                    if (composerStartRestartGroup.changed(shapeM2352RoundedCornerShape0680j_4)) {
                    }
                    i3 |= i19;
                } else {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                }
                i3 |= i19;
            } else {
                shapeM2352RoundedCornerShape0680j_4 = shape;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i14;
                }
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    } else {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                    }
                    float f5 = fM9424constructorimpl;
                    int i22 = i15;
                    long j112 = j13;
                    long j113 = j11;
                    long j114 = j12;
                    long j115 = j10;
                    boolean z8 = z5;
                    Shape shape6 = shape3;
                    ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z8, shape6, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i22 >> 27) & 14) | 805306368 | (i22 & 896) | ((i22 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    z4 = z8;
                    shape2 = shape6;
                    composer2 = composerStartRestartGroup;
                    f2 = f5;
                    j6 = j112;
                    j7 = j113;
                    j8 = j114;
                    j9 = j115;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    j6 = j5;
                    shape2 = shapeM2352RoundedCornerShape0680j_4;
                    j7 = j2;
                    j8 = j3;
                    j9 = j4;
                    composer2 = composerStartRestartGroup;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i16 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                } else {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                }
                float f6 = fM9424constructorimpl;
                int i23 = i15;
                long j116 = j13;
                long j117 = j11;
                long j118 = j12;
                long j119 = j10;
                boolean z9 = z5;
                Shape shape7 = shape3;
                ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z9, shape7, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i23 >> 27) & 14) | 805306368 | (i23 & 896) | ((i23 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                z4 = z9;
                shape2 = shape7;
                composer2 = composerStartRestartGroup;
                f2 = f6;
                j6 = j116;
                j7 = j117;
                j8 = j118;
                j9 = j119;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                j6 = j5;
                shape2 = shapeM2352RoundedCornerShape0680j_4;
                j7 = j2;
                j8 = j3;
                j9 = j4;
                composer2 = composerStartRestartGroup;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                j5 = j;
                if (composerStartRestartGroup.changed(j5)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                i3 |= 24576;
                i7 = i17;
            } else {
                i7 = i17;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(j3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(j4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                    if (composerStartRestartGroup.changed(shapeM2352RoundedCornerShape0680j_4)) {
                    }
                    i3 |= i19;
                } else {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                }
                i3 |= i19;
            } else {
                shapeM2352RoundedCornerShape0680j_4 = shape;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i14;
                }
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    } else {
                        if (i7 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        } else {
                            primaryBlue = j5;
                        }
                        if (i6 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j2;
                        }
                        if (i9 != 0) {
                            disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                        } else {
                            disabledPrimaryBlue = j3;
                        }
                        if (i11 != 0) {
                            jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU2 = j4;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                        }
                        if (i13 != 0) {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            j13 = primaryBlue;
                            fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                        } else {
                            j10 = jM6624getWhite0d7_KjU2;
                            shape3 = shapeM2352RoundedCornerShape0680j_4;
                            i15 = i3;
                            z5 = z2;
                            j11 = jM6624getWhite0d7_KjU;
                            j12 = disabledPrimaryBlue;
                            j13 = primaryBlue;
                            fM9424constructorimpl = f;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                    }
                    float f7 = fM9424constructorimpl;
                    int i24 = i15;
                    long j1110 = j13;
                    long j1111 = j11;
                    long j1112 = j12;
                    long j1113 = j10;
                    boolean z10 = z5;
                    Shape shape8 = shape3;
                    ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z10, shape8, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i24 >> 27) & 14) | 805306368 | (i24 & 896) | ((i24 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    z4 = z10;
                    shape2 = shape8;
                    composer2 = composerStartRestartGroup;
                    f2 = f7;
                    j6 = j1110;
                    j7 = j1111;
                    j8 = j1112;
                    j9 = j1113;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    j6 = j5;
                    shape2 = shapeM2352RoundedCornerShape0680j_4;
                    j7 = j2;
                    j8 = j3;
                    j9 = j4;
                    composer2 = composerStartRestartGroup;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i16 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                } else {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                }
                float f8 = fM9424constructorimpl;
                int i25 = i15;
                long j1114 = j13;
                long j1115 = j11;
                long j1116 = j12;
                long j1117 = j10;
                boolean z11 = z5;
                Shape shape9 = shape3;
                ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z11, shape9, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i25 >> 27) & 14) | 805306368 | (i25 & 896) | ((i25 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                z4 = z11;
                shape2 = shape9;
                composer2 = composerStartRestartGroup;
                f2 = f8;
                j6 = j1114;
                j7 = j1115;
                j8 = j1116;
                j9 = j1117;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                j6 = j5;
                shape2 = shapeM2352RoundedCornerShape0680j_4;
                j7 = j2;
                j8 = j3;
                j9 = j4;
                composer2 = composerStartRestartGroup;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        j5 = j;
        i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
            i7 = i17;
        } else {
            i7 = i17;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
        }
        i9 = i2 & 32;
        if (i9 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(j3)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        i11 = i2 & 64;
        if (i11 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(j4)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        }
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                shapeM2352RoundedCornerShape0680j_4 = shape;
                if (composerStartRestartGroup.changed(shapeM2352RoundedCornerShape0680j_4)) {
                }
                i3 |= i19;
            } else {
                shapeM2352RoundedCornerShape0680j_4 = shape;
            }
            i3 |= i19;
        } else {
            shapeM2352RoundedCornerShape0680j_4 = shape;
        }
        i13 = i2 & 256;
        if (i13 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i14;
            }
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i16 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                } else {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = j5;
                    }
                    if (i6 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j2;
                    }
                    if (i9 != 0) {
                        disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                    } else {
                        disabledPrimaryBlue = j3;
                    }
                    if (i11 != 0) {
                        jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU2 = j4;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                    }
                    if (i13 != 0) {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        j13 = primaryBlue;
                        fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                    } else {
                        j10 = jM6624getWhite0d7_KjU2;
                        shape3 = shapeM2352RoundedCornerShape0680j_4;
                        i15 = i3;
                        z5 = z2;
                        j11 = jM6624getWhite0d7_KjU;
                        j12 = disabledPrimaryBlue;
                        j13 = primaryBlue;
                        fM9424constructorimpl = f;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
                }
                float f9 = fM9424constructorimpl;
                int i26 = i15;
                long j1118 = j13;
                long j1119 = j11;
                long j11110 = j12;
                long j11111 = j10;
                boolean z12 = z5;
                Shape shape10 = shape3;
                ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z12, shape10, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i26 >> 27) & 14) | 805306368 | (i26 & 896) | ((i26 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                z4 = z12;
                shape2 = shape10;
                composer2 = composerStartRestartGroup;
                f2 = f9;
                j6 = j1118;
                j7 = j1119;
                j8 = j11110;
                j9 = j11111;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                j6 = j5;
                shape2 = shapeM2352RoundedCornerShape0680j_4;
                j7 = j2;
                j8 = j3;
                j9 = j4;
                composer2 = composerStartRestartGroup;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(onClick)) {
                i16 = GroupFlagsKt.HasMovableContentFlag;
            } else {
                i16 = 268435456;
            }
            i3 |= i16;
        }
        if ((i3 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i18 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                } else {
                    primaryBlue = j5;
                }
                if (i6 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j2;
                }
                if (i9 != 0) {
                    disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                } else {
                    disabledPrimaryBlue = j3;
                }
                if (i11 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                }
                if (i13 != 0) {
                    j10 = jM6624getWhite0d7_KjU2;
                    shape3 = shapeM2352RoundedCornerShape0680j_4;
                    i15 = i3;
                    j13 = primaryBlue;
                    fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                    z5 = z2;
                    j11 = jM6624getWhite0d7_KjU;
                    j12 = disabledPrimaryBlue;
                } else {
                    j10 = jM6624getWhite0d7_KjU2;
                    shape3 = shapeM2352RoundedCornerShape0680j_4;
                    i15 = i3;
                    z5 = z2;
                    j11 = jM6624getWhite0d7_KjU;
                    j12 = disabledPrimaryBlue;
                    j13 = primaryBlue;
                    fM9424constructorimpl = f;
                }
            } else {
                if (i7 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i18 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                } else {
                    primaryBlue = j5;
                }
                if (i6 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j2;
                }
                if (i9 != 0) {
                    disabledPrimaryBlue = ColorKt.getDisabledPrimaryBlue();
                } else {
                    disabledPrimaryBlue = j3;
                }
                if (i11 != 0) {
                    jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU2 = j4;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f));
                }
                if (i13 != 0) {
                    j10 = jM6624getWhite0d7_KjU2;
                    shape3 = shapeM2352RoundedCornerShape0680j_4;
                    i15 = i3;
                    j13 = primaryBlue;
                    fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
                    z5 = z2;
                    j11 = jM6624getWhite0d7_KjU;
                    j12 = disabledPrimaryBlue;
                } else {
                    j10 = jM6624getWhite0d7_KjU2;
                    shape3 = shapeM2352RoundedCornerShape0680j_4;
                    i15 = i3;
                    z5 = z2;
                    j11 = jM6624getWhite0d7_KjU;
                    j12 = disabledPrimaryBlue;
                    j13 = primaryBlue;
                    fM9424constructorimpl = f;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-391069422, i15, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton (CCCDefaultButton.kt:36)");
            }
            float f10 = fM9424constructorimpl;
            int i27 = i15;
            long j11112 = j13;
            long j11113 = j11;
            long j11114 = j12;
            long j11115 = j10;
            boolean z13 = z5;
            Shape shape11 = shape3;
            ButtonKt.Button(onClick, SizeKt.m2076height3ABfNKs(companion, fM9424constructorimpl), z13, shape11, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(j13, j11, j12, j10, composerStartRestartGroup, ((i15 >> 9) & 8190) | (ButtonDefaults.$stable << 12), 0), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1227842302, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$0(text, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i27 >> 27) & 14) | 805306368 | (i27 & 896) | ((i27 >> 12) & 7168), WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
            z4 = z13;
            shape2 = shape11;
            composer2 = composerStartRestartGroup;
            f2 = f10;
            j6 = j11112;
            j7 = j11113;
            j8 = j11114;
            j9 = j11115;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            z4 = z2;
            j6 = j5;
            shape2 = shapeM2352RoundedCornerShape0680j_4;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            composer2 = composerStartRestartGroup;
            f2 = f;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCDefaultButtonKt.CCCDefaultButton_A6OwG0Y$lambda$1(modifier3, text, z4, j6, j7, j8, j9, shape2, f2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CCCDefaultButton_A6OwG0Y$lambda$0(String str, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C49@1847L116:CCCDefaultButton.kt#odpykx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1227842302, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButton.<anonymous> (CCCDefaultButton.kt:49)");
            }
            TextKt.m4297TextNvy7gAk(str, null, 0L, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597440, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void CCCDefaultButtonPreview(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1732525579);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCDefaultButtonPreview)60@2106L1180:CCCDefaultButton.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732525579, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonPreview (CCCDefaultButton.kt:59)");
            }
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2044padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 35060589, "C68@2380L2,64@2233L160,74@2550L2,70@2402L161,84@2908L2,76@2572L349,94@3267L2,86@2930L350:CCCDefaultButton.kt#odpykx");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -691602015, "CC(remember):CCCDefaultButton.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default, "Continue", true, 0L, 0L, 0L, 0L, null, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 805306806, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -691596575, "CC(remember):CCCDefaultButton.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default2, "Continue", false, 0L, 0L, 0L, 0L, null, 0.0f, (Function0) objRememberedValue2, composerStartRestartGroup, 805306806, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            long grey46 = ColorKt.getGrey46();
            long jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            long grey47 = ColorKt.getGrey46();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -691585119, "CC(remember):CCCDefaultButton.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default3, "ADD TEAM", true, jM6624getWhite0d7_KjU, grey46, jM6586copywmQWz5c$default, grey47, null, 0.0f, (Function0) objRememberedValue3, composerStartRestartGroup, 807103926, 384);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
            long grey48 = ColorKt.getGrey46();
            long jM6586copywmQWz5c$default2 = Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            long grey49 = ColorKt.getGrey46();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -691573631, "CC(remember):CCCDefaultButton.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default4, "ADD TEAM", false, jM6624getWhite0d7_KjU2, grey48, jM6586copywmQWz5c$default2, grey49, null, 0.0f, (Function0) objRememberedValue4, composer2, 807103926, 384);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCDefaultButtonKt.CCCDefaultButtonPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
