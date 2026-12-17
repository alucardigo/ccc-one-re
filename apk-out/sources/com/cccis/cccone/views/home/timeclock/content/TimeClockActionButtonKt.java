package com.cccis.cccone.views.home.timeclock.content;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockActionButton.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001\u001aw\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"res", "", "Lcom/cccis/cccone/views/home/timeclock/content/TimeClockContentIcon;", "TimeClockActionButton", "", "label", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "iconTint", "borderColor", "verticalPadding", "Landroidx/compose/ui/unit/Dp;", "shape", "Landroidx/compose/ui/graphics/Shape;", "onClick", "Lkotlin/Function0;", "TimeClockActionButton-Zb8e94I", "(Ljava/lang/String;JJLandroidx/compose/ui/Modifier;Lcom/cccis/cccone/views/home/timeclock/content/TimeClockContentIcon;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;FLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TimeClockActionButtonPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockActionButtonKt {

    /* JADX INFO: compiled from: TimeClockActionButton.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeClockContentIcon.values().length];
            try {
                iArr[TimeClockContentIcon.Clock.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeClockContentIcon.SwitchWork.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeClockContentIcon.UnpaidBreak.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeClockContentIcon.PowerButton.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeClockContentIcon.Resume.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit TimeClockActionButtonPreview$lambda$1(int i, Composer composer, int i2) {
        TimeClockActionButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockActionButton_Zb8e94I$lambda$1(String str, long j, long j2, Modifier modifier, TimeClockContentIcon timeClockContentIcon, Color color, Color color2, float f, Shape shape, Function0 function0, int i, int i2, Composer composer, int i3) {
        m11018TimeClockActionButtonZb8e94I(str, j, j2, modifier, timeClockContentIcon, color, color2, f, shape, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final int res(TimeClockContentIcon timeClockContentIcon) {
        Intrinsics.checkNotNullParameter(timeClockContentIcon, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[timeClockContentIcon.ordinal()];
        if (i == 1) {
            return R.drawable.ic_timeclock_clock;
        }
        if (i == 2) {
            return R.drawable.ic_timeclock_switch;
        }
        if (i == 3) {
            return R.drawable.ic_timeclock_break_unpaid;
        }
        if (i == 4) {
            return R.drawable.ic_timeclock_power;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.ic_timeclock_resume;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0133  */
    /* JADX WARN: Code duplicated, block: B:101:0x0135  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:116:0x017e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0180  */
    /* JADX WARN: Code duplicated, block: B:119:0x0184  */
    /* JADX WARN: Code duplicated, block: B:121:0x0187  */
    /* JADX WARN: Code duplicated, block: B:123:0x018a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0191  */
    /* JADX WARN: Code duplicated, block: B:127:0x0197  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x026c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0278  */
    /* JADX WARN: Code duplicated, block: B:141:0x027c  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:146:0x02df  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:149:0x0325  */
    /* JADX WARN: Code duplicated, block: B:152:0x038b  */
    /* JADX WARN: Code duplicated, block: B:154:0x039b  */
    /* JADX WARN: Code duplicated, block: B:157:0x03af  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0122  */
    /* JADX INFO: renamed from: TimeClockActionButton-Zb8e94I, reason: not valid java name */
    public static final void m11018TimeClockActionButtonZb8e94I(final String label, final long j, final long j2, Modifier modifier, TimeClockContentIcon timeClockContentIcon, Color color, Color color2, float f, Shape shape, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        long j3;
        Modifier modifier2;
        int i4;
        int iOrdinal;
        int i5;
        int i6;
        Color color3;
        int i7;
        int i8;
        Color color4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z;
        Composer composer2;
        final TimeClockContentIcon timeClockContentIcon2;
        final float f2;
        final Shape shape2;
        final Modifier modifier3;
        final Color color5;
        final Color color6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        TimeClockContentIcon timeClockContentIcon3;
        float fM9424constructorimpl;
        Shape shapeM2352RoundedCornerShape0680j_4;
        TimeClockContentIcon timeClockContentIcon4;
        Color color7;
        Modifier modifier4;
        Color color8;
        int i13;
        float f3;
        Modifier.Companion companionM1466borderxT4_qwU;
        Function0<ComposeUiNode> constructor;
        Composer composer3;
        long jM6623getUnspecified0d7_KjU;
        int i14;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1689023970);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockActionButton)N(label,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,modifier,icon,iconTint:c#ui.graphics.Color,borderColor:c#ui.graphics.Color,verticalPadding:c#ui.unit.Dp,shape,onClick)68@2667L919:TimeClockActionButton.kt#j2e5ja");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(label) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            j3 = j;
            i3 |= composerStartRestartGroup.changed(j3) ? 32 : 16;
        } else {
            j3 = j;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        int i15 = i2 & 8;
        if (i15 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (timeClockContentIcon == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = timeClockContentIcon.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                color3 = color;
            } else {
                color3 = color;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(color3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                color4 = color2;
            } else {
                color4 = color2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(color4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & 256) == 0 || !composerStartRestartGroup.changed(shape)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i14 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i14 = 268435456;
                    }
                    i3 |= i14;
                }
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            timeClockContentIcon3 = null;
                        } else {
                            timeClockContentIcon3 = timeClockContentIcon;
                        }
                        if (i6 != 0) {
                            color3 = null;
                        }
                        if (i8 != 0) {
                            color4 = null;
                        }
                        if (i10 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if ((i2 & 256) != 0) {
                            timeClockContentIcon4 = timeClockContentIcon3;
                            color7 = color3;
                            modifier4 = modifier2;
                            color8 = color4;
                            i13 = i12 & (-234881025);
                            f3 = fM9424constructorimpl;
                            shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                        } else {
                            shapeM2352RoundedCornerShape0680j_4 = shape;
                            timeClockContentIcon4 = timeClockContentIcon3;
                            color7 = color3;
                            modifier4 = modifier2;
                            color8 = color4;
                            i13 = i12;
                            f3 = fM9424constructorimpl;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 256) != 0) {
                            timeClockContentIcon4 = timeClockContentIcon;
                            shapeM2352RoundedCornerShape0680j_4 = shape;
                            color7 = color3;
                            color8 = color4;
                            f3 = f;
                            i13 = i12 & (-234881025);
                            modifier4 = modifier2;
                        } else {
                            timeClockContentIcon4 = timeClockContentIcon;
                            shapeM2352RoundedCornerShape0680j_4 = shape;
                            color7 = color3;
                            modifier4 = modifier2;
                            color8 = color4;
                            i13 = i12;
                            f3 = f;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1689023970, i13, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockActionButton (TimeClockActionButton.kt:67)");
                    }
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(modifier4, shapeM2352RoundedCornerShape0680j_4), j3, null, 2, null);
                    companionM1466borderxT4_qwU = Modifier.INSTANCE;
                    if (color8 != null) {
                        companionM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(companionM1466borderxT4_qwU, Dp.m9424constructorimpl(1.0f), color8.m6597unboximpl(), shapeM2352RoundedCornerShape0680j_4);
                    }
                    int i16 = i13;
                    Modifier modifier5 = modifier4;
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default.then(companionM1466borderxT4_qwU), false, null, Role.m8610boximpl(Role.INSTANCE.m8617getButtono7Vup1c()), null, onClick, 11, null), 0.0f, f3, 1, null);
                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -321373178, "C87@3429L151:TimeClockActionButton.kt#j2e5ja");
                    if (timeClockContentIcon4 != null) {
                        composerStartRestartGroup.startReplaceGroup(-321360841);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "80@3165L32,79@3133L225,85@3371L39");
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(res(timeClockContentIcon4), composerStartRestartGroup, 0);
                        if (color7 != null) {
                            jM6623getUnspecified0d7_KjU = color7.m6597unboximpl();
                        } else {
                            jM6623getUnspecified0d7_KjU = Color.INSTANCE.m6623getUnspecified0d7_KjU();
                        }
                        IconKt.m3744Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), jM6623getUnspecified0d7_KjU, composerStartRestartGroup, Painter.$stable | 432, 0);
                        composer3 = composerStartRestartGroup;
                        SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer3, 6);
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composerStartRestartGroup;
                        composer3.startReplaceGroup(-321071580);
                        composer3.endReplaceGroup();
                    }
                    composer2 = composer3;
                    TextKt.m4297TextNvy7gAk(label, null, j2, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i16 & 14) | 1597440 | (i16 & 896), 0, 262058);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    timeClockContentIcon2 = timeClockContentIcon4;
                    color6 = color7;
                    color5 = color8;
                    modifier3 = modifier5;
                    shape2 = shapeM2352RoundedCornerShape0680j_4;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    timeClockContentIcon2 = timeClockContentIcon;
                    f2 = f;
                    shape2 = shape;
                    modifier3 = modifier2;
                    color5 = color4;
                    color6 = color3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimeClockActionButtonKt.TimeClockActionButton_Zb8e94I$lambda$1(label, j, j2, modifier3, timeClockContentIcon2, color6, color5, f2, shape2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 256) == 0 || !composerStartRestartGroup.changed(shape)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i14 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i14 = 268435456;
                }
                i3 |= i14;
            }
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        timeClockContentIcon3 = null;
                    } else {
                        timeClockContentIcon3 = timeClockContentIcon;
                    }
                    if (i6 != 0) {
                        color3 = null;
                    }
                    if (i8 != 0) {
                        color4 = null;
                    }
                    if (i10 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if ((i2 & 256) != 0) {
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12 & (-234881025);
                        f3 = fM9424constructorimpl;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                    } else {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12;
                        f3 = fM9424constructorimpl;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        timeClockContentIcon3 = null;
                    } else {
                        timeClockContentIcon3 = timeClockContentIcon;
                    }
                    if (i6 != 0) {
                        color3 = null;
                    }
                    if (i8 != 0) {
                        color4 = null;
                    }
                    if (i10 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if ((i2 & 256) != 0) {
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12 & (-234881025);
                        f3 = fM9424constructorimpl;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                    } else {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12;
                        f3 = fM9424constructorimpl;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1689023970, i13, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockActionButton (TimeClockActionButton.kt:67)");
                }
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(modifier4, shapeM2352RoundedCornerShape0680j_4), j3, null, 2, null);
                companionM1466borderxT4_qwU = Modifier.INSTANCE;
                if (color8 != null) {
                    companionM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(companionM1466borderxT4_qwU, Dp.m9424constructorimpl(1.0f), color8.m6597unboximpl(), shapeM2352RoundedCornerShape0680j_4);
                }
                int i17 = i13;
                Modifier modifier6 = modifier4;
                Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default2.then(companionM1466borderxT4_qwU), false, null, Role.m8610boximpl(Role.INSTANCE.m8617getButtono7Vup1c()), null, onClick, 11, null), 0.0f, f3, 1, null);
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -321373178, "C87@3429L151:TimeClockActionButton.kt#j2e5ja");
                if (timeClockContentIcon4 != null) {
                    composerStartRestartGroup.startReplaceGroup(-321360841);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "80@3165L32,79@3133L225,85@3371L39");
                    Painter painterPainterResource2 = PainterResources_androidKt.painterResource(res(timeClockContentIcon4), composerStartRestartGroup, 0);
                    if (color7 != null) {
                        jM6623getUnspecified0d7_KjU = color7.m6597unboximpl();
                    } else {
                        jM6623getUnspecified0d7_KjU = Color.INSTANCE.m6623getUnspecified0d7_KjU();
                    }
                    IconKt.m3744Iconww6aTOc(painterPainterResource2, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), jM6623getUnspecified0d7_KjU, composerStartRestartGroup, Painter.$stable | 432, 0);
                    composer3 = composerStartRestartGroup;
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer3, 6);
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(-321071580);
                    composer3.endReplaceGroup();
                }
                composer2 = composer3;
                TextKt.m4297TextNvy7gAk(label, null, j2, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i17 & 14) | 1597440 | (i17 & 896), 0, 262058);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                timeClockContentIcon2 = timeClockContentIcon4;
                color6 = color7;
                color5 = color8;
                modifier3 = modifier6;
                shape2 = shapeM2352RoundedCornerShape0680j_4;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                timeClockContentIcon2 = timeClockContentIcon;
                f2 = f;
                shape2 = shape;
                modifier3 = modifier2;
                color5 = color4;
                color6 = color3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockActionButtonKt.TimeClockActionButton_Zb8e94I$lambda$1(label, j, j2, modifier3, timeClockContentIcon2, color6, color5, f2, shape2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (timeClockContentIcon == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = timeClockContentIcon.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            color3 = color;
        } else {
            color3 = color;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(color3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            color4 = color2;
        } else {
            color4 = color2;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(color4)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 256) == 0 || !composerStartRestartGroup.changed(shape)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i14 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i14 = 268435456;
                }
                i3 |= i14;
            }
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        timeClockContentIcon3 = null;
                    } else {
                        timeClockContentIcon3 = timeClockContentIcon;
                    }
                    if (i6 != 0) {
                        color3 = null;
                    }
                    if (i8 != 0) {
                        color4 = null;
                    }
                    if (i10 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if ((i2 & 256) != 0) {
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12 & (-234881025);
                        f3 = fM9424constructorimpl;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                    } else {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12;
                        f3 = fM9424constructorimpl;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        timeClockContentIcon3 = null;
                    } else {
                        timeClockContentIcon3 = timeClockContentIcon;
                    }
                    if (i6 != 0) {
                        color3 = null;
                    }
                    if (i8 != 0) {
                        color4 = null;
                    }
                    if (i10 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if ((i2 & 256) != 0) {
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12 & (-234881025);
                        f3 = fM9424constructorimpl;
                        shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                    } else {
                        shapeM2352RoundedCornerShape0680j_4 = shape;
                        timeClockContentIcon4 = timeClockContentIcon3;
                        color7 = color3;
                        modifier4 = modifier2;
                        color8 = color4;
                        i13 = i12;
                        f3 = fM9424constructorimpl;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1689023970, i13, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockActionButton (TimeClockActionButton.kt:67)");
                }
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(modifier4, shapeM2352RoundedCornerShape0680j_4), j3, null, 2, null);
                companionM1466borderxT4_qwU = Modifier.INSTANCE;
                if (color8 != null) {
                    companionM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(companionM1466borderxT4_qwU, Dp.m9424constructorimpl(1.0f), color8.m6597unboximpl(), shapeM2352RoundedCornerShape0680j_4);
                }
                int i18 = i13;
                Modifier modifier7 = modifier4;
                Modifier modifierM2046paddingVpY3zN4$default3 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default3.then(companionM1466borderxT4_qwU), false, null, Role.m8610boximpl(Role.INSTANCE.m8617getButtono7Vup1c()), null, onClick, 11, null), 0.0f, f3, 1, null);
                Arrangement.HorizontalOrVertical center3 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(center3, centerVertically3, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default3);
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
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -321373178, "C87@3429L151:TimeClockActionButton.kt#j2e5ja");
                if (timeClockContentIcon4 != null) {
                    composerStartRestartGroup.startReplaceGroup(-321360841);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "80@3165L32,79@3133L225,85@3371L39");
                    Painter painterPainterResource3 = PainterResources_androidKt.painterResource(res(timeClockContentIcon4), composerStartRestartGroup, 0);
                    if (color7 != null) {
                        jM6623getUnspecified0d7_KjU = color7.m6597unboximpl();
                    } else {
                        jM6623getUnspecified0d7_KjU = Color.INSTANCE.m6623getUnspecified0d7_KjU();
                    }
                    IconKt.m3744Iconww6aTOc(painterPainterResource3, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), jM6623getUnspecified0d7_KjU, composerStartRestartGroup, Painter.$stable | 432, 0);
                    composer3 = composerStartRestartGroup;
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer3, 6);
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(-321071580);
                    composer3.endReplaceGroup();
                }
                composer2 = composer3;
                TextKt.m4297TextNvy7gAk(label, null, j2, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i18 & 14) | 1597440 | (i18 & 896), 0, 262058);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                timeClockContentIcon2 = timeClockContentIcon4;
                color6 = color7;
                color5 = color8;
                modifier3 = modifier7;
                shape2 = shapeM2352RoundedCornerShape0680j_4;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                timeClockContentIcon2 = timeClockContentIcon;
                f2 = f;
                shape2 = shape;
                modifier3 = modifier2;
                color5 = color4;
                color6 = color3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockActionButtonKt.TimeClockActionButton_Zb8e94I$lambda$1(label, j, j2, modifier3, timeClockContentIcon2, color6, color5, f2, shape2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        if ((i & 100663296) != 0) {
            i3 |= ((i2 & 256) == 0 || !composerStartRestartGroup.changed(shape)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
        }
        if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(onClick)) {
                i14 = GroupFlagsKt.HasMovableContentFlag;
            } else {
                i14 = 268435456;
            }
            i3 |= i14;
        }
        i12 = i3;
        if ((i3 & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    timeClockContentIcon3 = null;
                } else {
                    timeClockContentIcon3 = timeClockContentIcon;
                }
                if (i6 != 0) {
                    color3 = null;
                }
                if (i8 != 0) {
                    color4 = null;
                }
                if (i10 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if ((i2 & 256) != 0) {
                    timeClockContentIcon4 = timeClockContentIcon3;
                    color7 = color3;
                    modifier4 = modifier2;
                    color8 = color4;
                    i13 = i12 & (-234881025);
                    f3 = fM9424constructorimpl;
                    shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                } else {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                    timeClockContentIcon4 = timeClockContentIcon3;
                    color7 = color3;
                    modifier4 = modifier2;
                    color8 = color4;
                    i13 = i12;
                    f3 = fM9424constructorimpl;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    timeClockContentIcon3 = null;
                } else {
                    timeClockContentIcon3 = timeClockContentIcon;
                }
                if (i6 != 0) {
                    color3 = null;
                }
                if (i8 != 0) {
                    color4 = null;
                }
                if (i10 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(10.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if ((i2 & 256) != 0) {
                    timeClockContentIcon4 = timeClockContentIcon3;
                    color7 = color3;
                    modifier4 = modifier2;
                    color8 = color4;
                    i13 = i12 & (-234881025);
                    f3 = fM9424constructorimpl;
                    shapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f));
                } else {
                    shapeM2352RoundedCornerShape0680j_4 = shape;
                    timeClockContentIcon4 = timeClockContentIcon3;
                    color7 = color3;
                    modifier4 = modifier2;
                    color8 = color4;
                    i13 = i12;
                    f3 = fM9424constructorimpl;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1689023970, i13, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockActionButton (TimeClockActionButton.kt:67)");
            }
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(modifier4, shapeM2352RoundedCornerShape0680j_4), j3, null, 2, null);
            companionM1466borderxT4_qwU = Modifier.INSTANCE;
            if (color8 != null) {
                companionM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(companionM1466borderxT4_qwU, Dp.m9424constructorimpl(1.0f), color8.m6597unboximpl(), shapeM2352RoundedCornerShape0680j_4);
            }
            int i19 = i13;
            Modifier modifier8 = modifier4;
            Modifier modifierM2046paddingVpY3zN4$default4 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default4.then(companionM1466borderxT4_qwU), false, null, Role.m8610boximpl(Role.INSTANCE.m8617getButtono7Vup1c()), null, onClick, 11, null), 0.0f, f3, 1, null);
            Arrangement.HorizontalOrVertical center4 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(center4, centerVertically4, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default4);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -321373178, "C87@3429L151:TimeClockActionButton.kt#j2e5ja");
            if (timeClockContentIcon4 != null) {
                composerStartRestartGroup.startReplaceGroup(-321360841);
                ComposerKt.sourceInformation(composerStartRestartGroup, "80@3165L32,79@3133L225,85@3371L39");
                Painter painterPainterResource4 = PainterResources_androidKt.painterResource(res(timeClockContentIcon4), composerStartRestartGroup, 0);
                if (color7 != null) {
                    jM6623getUnspecified0d7_KjU = color7.m6597unboximpl();
                } else {
                    jM6623getUnspecified0d7_KjU = Color.INSTANCE.m6623getUnspecified0d7_KjU();
                }
                IconKt.m3744Iconww6aTOc(painterPainterResource4, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), jM6623getUnspecified0d7_KjU, composerStartRestartGroup, Painter.$stable | 432, 0);
                composer3 = composerStartRestartGroup;
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer3, 6);
                composer3.endReplaceGroup();
            } else {
                composer3 = composerStartRestartGroup;
                composer3.startReplaceGroup(-321071580);
                composer3.endReplaceGroup();
            }
            composer2 = composer3;
            TextKt.m4297TextNvy7gAk(label, null, j2, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i19 & 14) | 1597440 | (i19 & 896), 0, 262058);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            timeClockContentIcon2 = timeClockContentIcon4;
            color6 = color7;
            color5 = color8;
            modifier3 = modifier8;
            shape2 = shapeM2352RoundedCornerShape0680j_4;
            f2 = f3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            timeClockContentIcon2 = timeClockContentIcon;
            f2 = f;
            shape2 = shape;
            modifier3 = modifier2;
            color5 = color4;
            color6 = color3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockActionButtonKt.TimeClockActionButton_Zb8e94I$lambda$1(label, j, j2, modifier3, timeClockContentIcon2, color6, color5, f2, shape2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockActionButtonPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-332270292);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockActionButtonPreview)99@3728L1626:TimeClockActionButton.kt#j2e5ja");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332270292, i, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonPreview (TimeClockActionButton.kt:98)");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 295530616, "C111@4171L2,104@3887L297,115@4248L1100:TimeClockActionButton.kt#j2e5ja");
            long green = ColorKt.getGreen();
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            TimeClockContentIcon timeClockContentIcon = TimeClockContentIcon.Clock;
            Color colorM6577boximpl = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1533561528, "CC(remember):TimeClockActionButton.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m11018TimeClockActionButtonZb8e94I("CLOCK IN", green, jM6624getWhite0d7_KjU, modifierFillMaxWidth$default, timeClockContentIcon, colorM6577boximpl, null, 0.0f, null, (Function0) objRememberedValue, composerStartRestartGroup, 805531062, 448);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -876765963, "C123@4629L2,116@4318L328,132@4970L2,125@4659L328,141@5321L2,134@5000L338:TimeClockActionButton.kt#j2e5ja");
            long green2 = ColorKt.getGreen();
            long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TimeClockContentIcon timeClockContentIcon2 = TimeClockContentIcon.SwitchWork;
            Color colorM6577boximpl2 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -998105164, "CC(remember):TimeClockActionButton.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m11018TimeClockActionButtonZb8e94I("Switch", green2, jM6624getWhite0d7_KjU2, modifierWeight$default, timeClockContentIcon2, colorM6577boximpl2, null, 0.0f, null, (Function0) objRememberedValue2, composerStartRestartGroup, 805527990, 448);
            long primaryBg = ColorKt.getPrimaryBg();
            long primaryText = ColorKt.getPrimaryText();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TimeClockContentIcon timeClockContentIcon3 = TimeClockContentIcon.UnpaidBreak;
            Color colorM6577boximpl3 = Color.m6577boximpl(ColorKt.getMidGrey());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -998094252, "CC(remember):TimeClockActionButton.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m11018TimeClockActionButtonZb8e94I("Break", primaryBg, primaryText, modifierWeight$default2, timeClockContentIcon3, colorM6577boximpl3, null, 0.0f, null, (Function0) objRememberedValue3, composerStartRestartGroup, 805527990, 448);
            long primaryBlue = ColorKt.getPrimaryBlue();
            long jM6624getWhite0d7_KjU3 = Color.INSTANCE.m6624getWhite0d7_KjU();
            Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TimeClockContentIcon timeClockContentIcon4 = TimeClockContentIcon.PowerButton;
            Color colorM6577boximpl4 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -998083020, "CC(remember):TimeClockActionButton.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m11018TimeClockActionButtonZb8e94I("Clock Out", primaryBlue, jM6624getWhite0d7_KjU3, modifierWeight$default3, timeClockContentIcon4, colorM6577boximpl4, null, 0.0f, null, (Function0) objRememberedValue4, composerStartRestartGroup, 805527990, 448);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockActionButtonKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockActionButtonKt.TimeClockActionButtonPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
