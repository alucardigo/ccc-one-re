package com.cccis.cccone.app.ui.compose.component;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCNavigationHeaderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"CCCNavigationHeaderView", "", LinkHeader.Parameters.Title, "", "isCloseButtonVisible", "", "isBackButtonVisible", "isBackArrowVisible", "isFlat", "isTitleCenterAligned", "elevation", "Landroidx/compose/ui/unit/Dp;", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "onCloseOrBackPressed", "Lkotlin/Function0;", "CCCNavigationHeaderView-V-95POc", "(Ljava/lang/String;ZZZZZFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewNavigationHeader", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCNavigationHeaderViewKt {
    static final Unit CCCNavigationHeaderView_V_95POc$lambda$4(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, Function3 function3, Function0 function0, int i, int i2, Composer composer, int i3) {
        m10664CCCNavigationHeaderViewV95POc(str, z, z2, z3, z4, z5, f, function3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PreviewNavigationHeader$lambda$0(int i, Composer composer, int i2) {
        PreviewNavigationHeader(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit CCCNavigationHeaderView_V_95POc$lambda$0(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "<this>");
        ComposerKt.sourceInformation(composer, "C:CCCNavigationHeaderView.kt#odpykx");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-27690997, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView.<anonymous> (CCCNavigationHeaderView.kt:52)");
            }
            if (z) {
                composer.startReplaceGroup(-308621900);
                ComposerKt.sourceInformation(composer, "53@2327L3,53@2316L235");
                ComposerKt.sourceInformationMarkerStart(composer, -841238994, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CCCNavigationHeaderViewKt.INSTANCE.m10674getLambda$1589848221$androidApp(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-308373001);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0164  */
    /* JADX WARN: Code duplicated, block: B:112:0x0167  */
    /* JADX WARN: Code duplicated, block: B:114:0x016a  */
    /* JADX WARN: Code duplicated, block: B:116:0x016d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0170  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x0182  */
    /* JADX WARN: Code duplicated, block: B:125:0x0188  */
    /* JADX WARN: Code duplicated, block: B:126:0x019d  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:142:0x0220  */
    /* JADX WARN: Code duplicated, block: B:143:0x0222  */
    /* JADX WARN: Code duplicated, block: B:146:0x022b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0233  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x010d  */
    /* JADX WARN: Code duplicated, block: B:94:0x011d  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0128  */
    /* JADX INFO: renamed from: CCCNavigationHeaderView-V-95POc, reason: not valid java name */
    public static final void m10664CCCNavigationHeaderViewV95POc(final String title, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, final Function0<Unit> onCloseOrBackPressed, Composer composer, final int i, final int i2) {
        int i3;
        boolean z6;
        int i4;
        final boolean z7;
        int i5;
        int i6;
        boolean z8;
        int i7;
        int i8;
        boolean z9;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        Composer composer2;
        final boolean z11;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4;
        final boolean z12;
        final boolean z13;
        final boolean z14;
        final boolean z15;
        final float f2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z16;
        float fDimensionResource;
        int i15;
        final boolean z17;
        float f3;
        final boolean z18;
        int i16;
        final boolean z19;
        final boolean z20;
        boolean z21;
        int i17;
        float fM9424constructorimpl;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        boolean z22;
        boolean z23;
        Object objRememberedValue2;
        int i18;
        int i19;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onCloseOrBackPressed, "onCloseOrBackPressed");
        Composer composerStartRestartGroup = composer.startRestartGroup(183809732);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCNavigationHeaderView)N(title,isCloseButtonVisible,isBackButtonVisible,isBackArrowVisible,isFlat,isTitleCenterAligned,elevation:c#ui.unit.Dp,actions,onCloseOrBackPressed)66@2636L119,67@2780L41,70@2923L24,72@2965L75,72@2953L87,79@3073L747,96@3847L1481,78@3046L2470:CCCNavigationHeaderView.kt#odpykx");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i20 = i2 & 2;
        if (i20 == 0) {
            if ((i & 48) == 0) {
                z6 = z;
                i3 |= composerStartRestartGroup.changed(z6) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z7 = z2;
                    if (composerStartRestartGroup.changed(z7)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z8 = z3;
                        if (composerStartRestartGroup.changed(z8)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            z9 = z4;
                            if (composerStartRestartGroup.changed(z9)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 32;
                        if (i10 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changed(z5)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        if ((i & 1572864) != 0) {
                            if ((i2 & 64) == 0 || !composerStartRestartGroup.changed(f)) {
                                i19 = 524288;
                            } else {
                                i19 = 1048576;
                            }
                            i3 |= i19;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (composerStartRestartGroup.changedInstance(function3)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            if ((i & 100663296) == 0) {
                                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                                }
                                i3 |= i18;
                            }
                            i14 = i3;
                            if ((i3 & 38347923) != 38347922) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                                composerStartRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i20 != 0) {
                                        z6 = false;
                                    }
                                    if (i4 != 0) {
                                        z7 = false;
                                    }
                                    if (i6 != 0) {
                                        z8 = false;
                                    }
                                    if (i8 != 0) {
                                        z9 = false;
                                    }
                                    if (i10 != 0) {
                                        z16 = false;
                                    } else {
                                        z16 = z5;
                                    }
                                    if ((i2 & 64) != 0) {
                                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                        i15 = i14 & (-3670017);
                                    } else {
                                        fDimensionResource = f;
                                        i15 = i14;
                                    }
                                    if (i12 != 0) {
                                        z17 = z16;
                                        f3 = fDimensionResource;
                                        z18 = z6;
                                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                            }
                                        }, composerStartRestartGroup, 54);
                                    } else {
                                        z17 = z16;
                                        f3 = fDimensionResource;
                                    }
                                    z19 = z7;
                                    z20 = z8;
                                    z21 = z9;
                                    i16 = i15;
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                                    }
                                    if (z18) {
                                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                                    } else {
                                        i17 = R.drawable.ic_nav_home;
                                    }
                                    final Painter painterPainterResource = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                                    final Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                                    if (z21) {
                                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                                    } else {
                                        fM9424constructorimpl = f3;
                                    }
                                    final float fM9424constructorimpl2 = Dp.m9424constructorimpl(23.0f);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    coroutineScope = (CoroutineScope) objRememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    boolean z24 = z21;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
                                    if ((234881024 & i16) == 67108864) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    z23 = zChangedInstance | z22;
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!z23 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                                    boolean z25 = z17;
                                    composer2 = composerStartRestartGroup;
                                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl2, painterPainterResource2, z18, painterPainterResource, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    boolean z26 = z19;
                                    z14 = z20;
                                    z13 = z26;
                                    z15 = z24;
                                    z11 = z25;
                                    z12 = z18;
                                    function4 = function3;
                                    f2 = f3;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i15 = i14 & (-3670017);
                                        z17 = z5;
                                        f3 = f;
                                    } else {
                                        z17 = z5;
                                        f3 = f;
                                        function3 = function3;
                                        z18 = z6;
                                        z19 = z7;
                                        z20 = z8;
                                        z21 = z9;
                                        i16 = i14;
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                                    }
                                    if (z18) {
                                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                                    } else {
                                        i17 = R.drawable.ic_nav_home;
                                    }
                                    final Painter painterPainterResource3 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                                    final Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                                    if (z21) {
                                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                                    } else {
                                        fM9424constructorimpl = f3;
                                    }
                                    final float fM9424constructorimpl3 = Dp.m9424constructorimpl(23.0f);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    coroutineScope = (CoroutineScope) objRememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    boolean z27 = z21;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope);
                                    if ((234881024 & i16) == 67108864) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    z23 = zChangedInstance2 | z22;
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!z23) {
                                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    } else {
                                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                                    boolean z28 = z17;
                                    composer2 = composerStartRestartGroup;
                                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl3, painterPainterResource4, z18, painterPainterResource3, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    boolean z29 = z19;
                                    z14 = z20;
                                    z13 = z29;
                                    z15 = z27;
                                    z11 = z28;
                                    z12 = z18;
                                    function4 = function3;
                                    f2 = f3;
                                }
                                z18 = z6;
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                                }
                                if (z18) {
                                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                                } else {
                                    i17 = R.drawable.ic_nav_home;
                                }
                                final Painter painterPainterResource5 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                                final Painter painterPainterResource6 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                                if (z21) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                                } else {
                                    fM9424constructorimpl = f3;
                                }
                                final float fM9424constructorimpl4 = Dp.m9424constructorimpl(23.0f);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                coroutineScope = (CoroutineScope) objRememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                boolean z210 = z21;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope);
                                if ((234881024 & i16) == 67108864) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                z23 = zChangedInstance3 | z22;
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!z23) {
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                                boolean z211 = z17;
                                composer2 = composerStartRestartGroup;
                                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl4, painterPainterResource6, z18, painterPainterResource5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                boolean z212 = z19;
                                z14 = z20;
                                z13 = z212;
                                z15 = z210;
                                z11 = z211;
                                z12 = z18;
                                function4 = function3;
                                f2 = f3;
                            } else {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                z11 = z5;
                                function4 = function3;
                                z12 = z6;
                                z13 = z7;
                                z14 = z8;
                                z15 = z9;
                                f2 = f;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i3 |= 12582912;
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                i18 = 67108864;
                            } else {
                                i18 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i18;
                        }
                        i14 = i3;
                        if ((i3 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                            if ((i & 1) != 0) {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            } else {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                            }
                            if (z18) {
                                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                            } else {
                                i17 = R.drawable.ic_nav_home;
                            }
                            final Painter painterPainterResource7 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                            final Painter painterPainterResource8 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                            if (z21) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f3;
                            }
                            final float fM9424constructorimpl5 = Dp.m9424constructorimpl(23.0f);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z213 = z21;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope);
                            if ((234881024 & i16) == 67108864) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zChangedInstance4 | z22;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z23) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                            boolean z214 = z17;
                            composer2 = composerStartRestartGroup;
                            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl5, painterPainterResource8, z18, painterPainterResource7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            boolean z215 = z19;
                            z14 = z20;
                            z13 = z215;
                            z15 = z213;
                            z11 = z214;
                            z12 = z18;
                            function4 = function3;
                            f2 = f3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            z11 = z5;
                            function4 = function3;
                            z12 = z6;
                            z13 = z7;
                            z14 = z8;
                            z15 = z9;
                            f2 = f;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    z9 = z4;
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i3 |= i19;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                i18 = 67108864;
                            } else {
                                i18 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i18;
                        }
                        i14 = i3;
                        if ((i3 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                            if ((i & 1) != 0) {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            } else {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                            }
                            if (z18) {
                                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                            } else {
                                i17 = R.drawable.ic_nav_home;
                            }
                            final Painter painterPainterResource9 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                            final Painter painterPainterResource10 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                            if (z21) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f3;
                            }
                            final float fM9424constructorimpl6 = Dp.m9424constructorimpl(23.0f);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z216 = z21;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope);
                            if ((234881024 & i16) == 67108864) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zChangedInstance5 | z22;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z23) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                            boolean z217 = z17;
                            composer2 = composerStartRestartGroup;
                            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl6, painterPainterResource10, z18, painterPainterResource9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            boolean z218 = z19;
                            z14 = z20;
                            z13 = z218;
                            z15 = z216;
                            z11 = z217;
                            z12 = z18;
                            function4 = function3;
                            f2 = f3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            z11 = z5;
                            function4 = function3;
                            z12 = z6;
                            z13 = z7;
                            z14 = z8;
                            z15 = z9;
                            f2 = f;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 12582912;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource11 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource12 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl7 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z219 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance6 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z2110 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl7, painterPainterResource12, z18, painterPainterResource11, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z2111 = z19;
                        z14 = z20;
                        z13 = z2111;
                        z15 = z219;
                        z11 = z2110;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                z8 = z3;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i3 |= i19;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                i18 = 67108864;
                            } else {
                                i18 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i18;
                        }
                        i14 = i3;
                        if ((i3 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                            if ((i & 1) != 0) {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            } else {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                            }
                            if (z18) {
                                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                            } else {
                                i17 = R.drawable.ic_nav_home;
                            }
                            final Painter painterPainterResource13 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                            final Painter painterPainterResource14 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                            if (z21) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f3;
                            }
                            final float fM9424constructorimpl8 = Dp.m9424constructorimpl(23.0f);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z2112 = z21;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(coroutineScope);
                            if ((234881024 & i16) == 67108864) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zChangedInstance7 | z22;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z23) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                            boolean z2113 = z17;
                            composer2 = composerStartRestartGroup;
                            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl8, painterPainterResource14, z18, painterPainterResource13, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            boolean z2114 = z19;
                            z14 = z20;
                            z13 = z2114;
                            z15 = z2112;
                            z11 = z2113;
                            z12 = z18;
                            function4 = function3;
                            f2 = f3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            z11 = z5;
                            function4 = function3;
                            z12 = z6;
                            z13 = z7;
                            z14 = z8;
                            z15 = z9;
                            f2 = f;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 12582912;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource15 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource16 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl9 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z2115 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance8 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z2116 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl9, painterPainterResource16, z18, painterPainterResource15, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z2117 = z19;
                        z14 = z20;
                        z13 = z2117;
                        z15 = z2115;
                        z11 = z2116;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z9 = z4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource17 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource18 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl10 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z2118 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance9 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z2119 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl10, painterPainterResource18, z18, painterPainterResource17, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z21110 = z19;
                        z14 = z20;
                        z13 = z21110;
                        z15 = z2118;
                        z11 = z2119;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource19 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource110 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl11 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z21111 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance10 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z21112 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl11, painterPainterResource110, z18, painterPainterResource19, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z21113 = z19;
                    z14 = z20;
                    z13 = z21113;
                    z15 = z21111;
                    z11 = z21112;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z7 = z2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z8 = z3;
                    if (composerStartRestartGroup.changed(z8)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i3 |= i19;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                i18 = 67108864;
                            } else {
                                i18 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i18;
                        }
                        i14 = i3;
                        if ((i3 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                            if ((i & 1) != 0) {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            } else {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                            }
                            if (z18) {
                                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                            } else {
                                i17 = R.drawable.ic_nav_home;
                            }
                            final Painter painterPainterResource111 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                            final Painter painterPainterResource112 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                            if (z21) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f3;
                            }
                            final float fM9424constructorimpl12 = Dp.m9424constructorimpl(23.0f);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z21114 = z21;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                            boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(coroutineScope);
                            if ((234881024 & i16) == 67108864) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zChangedInstance11 | z22;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z23) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                            boolean z21115 = z17;
                            composer2 = composerStartRestartGroup;
                            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl12, painterPainterResource112, z18, painterPainterResource111, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            boolean z21116 = z19;
                            z14 = z20;
                            z13 = z21116;
                            z15 = z21114;
                            z11 = z21115;
                            z12 = z18;
                            function4 = function3;
                            f2 = f3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            z11 = z5;
                            function4 = function3;
                            z12 = z6;
                            z13 = z7;
                            z14 = z8;
                            z15 = z9;
                            f2 = f;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 12582912;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource113 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource114 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl13 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z21117 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance12 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z21118 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl13, painterPainterResource114, z18, painterPainterResource113, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z21119 = z19;
                        z14 = z20;
                        z13 = z21119;
                        z15 = z21117;
                        z11 = z21118;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z9 = z4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource115 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource116 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl14 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z211110 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance13 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z211111 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl14, painterPainterResource116, z18, painterPainterResource115, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z211112 = z19;
                        z14 = z20;
                        z13 = z211112;
                        z15 = z211110;
                        z11 = z211111;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource117 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource118 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl15 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z211113 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance14 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z211114 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl15, painterPainterResource118, z18, painterPainterResource117, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z211115 = z19;
                    z14 = z20;
                    z13 = z211115;
                    z15 = z211113;
                    z11 = z211114;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z8 = z3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource119 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource1110 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl16 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z211116 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance15 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance15 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z211117 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl16, painterPainterResource1110, z18, painterPainterResource119, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z211118 = z19;
                        z14 = z20;
                        z13 = z211118;
                        z15 = z211116;
                        z11 = z211117;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource1111 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource1112 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl17 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z211119 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance16 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance16 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z2111110 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl17, painterPainterResource1112, z18, painterPainterResource1111, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z2111111 = z19;
                    z14 = z20;
                    z13 = z2111111;
                    z15 = z211119;
                    z11 = z2111110;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z9 = z4;
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i3 |= i19;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource1113 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource1114 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl18 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z2111112 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance17 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance17 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z2111113 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl18, painterPainterResource1114, z18, painterPainterResource1113, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z2111114 = z19;
                    z14 = z20;
                    z13 = z2111114;
                    z15 = z2111112;
                    z11 = z2111113;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i18;
            }
            i14 = i3;
            if ((i3 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                } else {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                }
                if (z18) {
                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                } else {
                    i17 = R.drawable.ic_nav_home;
                }
                final Painter painterPainterResource1115 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                final Painter painterPainterResource1116 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                if (z21) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                final float fM9424constructorimpl19 = Dp.m9424constructorimpl(23.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z2111115 = z21;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                boolean zChangedInstance18 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((234881024 & i16) == 67108864) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zChangedInstance18 | z22;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z23) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                boolean z2111116 = z17;
                composer2 = composerStartRestartGroup;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl19, painterPainterResource1116, z18, painterPainterResource1115, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                boolean z2111117 = z19;
                z14 = z20;
                z13 = z2111117;
                z15 = z2111115;
                z11 = z2111116;
                z12 = z18;
                function4 = function3;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z11 = z5;
                function4 = function3;
                z12 = z6;
                z13 = z7;
                z14 = z8;
                z15 = z9;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z6 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z7 = z2;
                if (composerStartRestartGroup.changed(z7)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z8 = z3;
                    if (composerStartRestartGroup.changed(z8)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i3 |= i19;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                                i18 = 67108864;
                            } else {
                                i18 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i18;
                        }
                        i14 = i3;
                        if ((i3 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                            if ((i & 1) != 0) {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            } else {
                                if (i20 != 0) {
                                    z6 = false;
                                }
                                if (i4 != 0) {
                                    z7 = false;
                                }
                                if (i6 != 0) {
                                    z8 = false;
                                }
                                if (i8 != 0) {
                                    z9 = false;
                                }
                                if (i10 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z5;
                                }
                                if ((i2 & 64) != 0) {
                                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                    i15 = i14 & (-3670017);
                                } else {
                                    fDimensionResource = f;
                                    i15 = i14;
                                }
                                if (i12 != 0) {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerStartRestartGroup, 54);
                                } else {
                                    z17 = z16;
                                    f3 = fDimensionResource;
                                    z18 = z6;
                                }
                                z19 = z7;
                                z20 = z8;
                                z21 = z9;
                                i16 = i15;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                            }
                            if (z18) {
                                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                            } else {
                                i17 = R.drawable.ic_nav_home;
                            }
                            final Painter painterPainterResource1117 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                            final Painter painterPainterResource1118 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                            if (z21) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            } else {
                                fM9424constructorimpl = f3;
                            }
                            final float fM9424constructorimpl110 = Dp.m9424constructorimpl(23.0f);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z2111118 = z21;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                            boolean zChangedInstance19 = composerStartRestartGroup.changedInstance(coroutineScope);
                            if ((234881024 & i16) == 67108864) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zChangedInstance19 | z22;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z23) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                            boolean z2111119 = z17;
                            composer2 = composerStartRestartGroup;
                            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl110, painterPainterResource1118, z18, painterPainterResource1117, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            boolean z21111110 = z19;
                            z14 = z20;
                            z13 = z21111110;
                            z15 = z2111118;
                            z11 = z2111119;
                            z12 = z18;
                            function4 = function3;
                            f2 = f3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            z11 = z5;
                            function4 = function3;
                            z12 = z6;
                            z13 = z7;
                            z14 = z8;
                            z15 = z9;
                            f2 = f;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 12582912;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource1119 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource11110 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl111 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z21111111 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance110 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance110 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z21111112 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl111, painterPainterResource11110, z18, painterPainterResource1119, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z21111113 = z19;
                        z14 = z20;
                        z13 = z21111113;
                        z15 = z21111111;
                        z11 = z21111112;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z9 = z4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource11111 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource11112 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl112 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z21111114 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance111 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance111 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z21111115 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl112, painterPainterResource11112, z18, painterPainterResource11111, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z21111116 = z19;
                        z14 = z20;
                        z13 = z21111116;
                        z15 = z21111114;
                        z11 = z21111115;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource11113 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource11114 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl113 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z21111117 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance112 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance112 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z21111118 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl113, painterPainterResource11114, z18, painterPainterResource11113, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z21111119 = z19;
                    z14 = z20;
                    z13 = z21111119;
                    z15 = z21111117;
                    z11 = z21111118;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z8 = z3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource11115 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource11116 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl114 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z211111110 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance113 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance113 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z211111111 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl114, painterPainterResource11116, z18, painterPainterResource11115, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z211111112 = z19;
                        z14 = z20;
                        z13 = z211111112;
                        z15 = z211111110;
                        z11 = z211111111;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource11117 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource11118 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl115 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z211111113 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance114 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance114 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z211111114 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl115, painterPainterResource11118, z18, painterPainterResource11117, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z211111115 = z19;
                    z14 = z20;
                    z13 = z211111115;
                    z15 = z211111113;
                    z11 = z211111114;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z9 = z4;
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i3 |= i19;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource11119 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource111110 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl116 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z211111116 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance115 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance115 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z211111117 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl116, painterPainterResource111110, z18, painterPainterResource11119, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z211111118 = z19;
                    z14 = z20;
                    z13 = z211111118;
                    z15 = z211111116;
                    z11 = z211111117;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i18;
            }
            i14 = i3;
            if ((i3 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                } else {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                }
                if (z18) {
                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                } else {
                    i17 = R.drawable.ic_nav_home;
                }
                final Painter painterPainterResource111111 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                final Painter painterPainterResource111112 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                if (z21) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                final float fM9424constructorimpl117 = Dp.m9424constructorimpl(23.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z211111119 = z21;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                boolean zChangedInstance116 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((234881024 & i16) == 67108864) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zChangedInstance116 | z22;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z23) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                boolean z2111111110 = z17;
                composer2 = composerStartRestartGroup;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl117, painterPainterResource111112, z18, painterPainterResource111111, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                boolean z2111111111 = z19;
                z14 = z20;
                z13 = z2111111111;
                z15 = z211111119;
                z11 = z2111111110;
                z12 = z18;
                function4 = function3;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z11 = z5;
                function4 = function3;
                z12 = z6;
                z13 = z7;
                z14 = z8;
                z15 = z9;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z7 = z2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z8 = z3;
                if (composerStartRestartGroup.changed(z8)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i3 |= i19;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                            i18 = 67108864;
                        } else {
                            i18 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i18;
                    }
                    i14 = i3;
                    if ((i3 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                        if ((i & 1) != 0) {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        } else {
                            if (i20 != 0) {
                                z6 = false;
                            }
                            if (i4 != 0) {
                                z7 = false;
                            }
                            if (i6 != 0) {
                                z8 = false;
                            }
                            if (i8 != 0) {
                                z9 = false;
                            }
                            if (i10 != 0) {
                                z16 = false;
                            } else {
                                z16 = z5;
                            }
                            if ((i2 & 64) != 0) {
                                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                                i15 = i14 & (-3670017);
                            } else {
                                fDimensionResource = f;
                                i15 = i14;
                            }
                            if (i12 != 0) {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                                function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerStartRestartGroup, 54);
                            } else {
                                z17 = z16;
                                f3 = fDimensionResource;
                                z18 = z6;
                            }
                            z19 = z7;
                            z20 = z8;
                            z21 = z9;
                            i16 = i15;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                        }
                        if (z18) {
                            i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                        } else {
                            i17 = R.drawable.ic_nav_home;
                        }
                        final Painter painterPainterResource111113 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                        final Painter painterPainterResource111114 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                        if (z21) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        } else {
                            fM9424constructorimpl = f3;
                        }
                        final float fM9424constructorimpl118 = Dp.m9424constructorimpl(23.0f);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z2111111112 = z21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                        boolean zChangedInstance117 = composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((234881024 & i16) == 67108864) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zChangedInstance117 | z22;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z23) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        boolean z2111111113 = z17;
                        composer2 = composerStartRestartGroup;
                        AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl118, painterPainterResource111114, z18, painterPainterResource111113, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        boolean z2111111114 = z19;
                        z14 = z20;
                        z13 = z2111111114;
                        z15 = z2111111112;
                        z11 = z2111111113;
                        z12 = z18;
                        function4 = function3;
                        f2 = f3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z11 = z5;
                        function4 = function3;
                        z12 = z6;
                        z13 = z7;
                        z14 = z8;
                        z15 = z9;
                        f2 = f;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource111115 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource111116 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl119 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z2111111115 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance118 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance118 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z2111111116 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl119, painterPainterResource111116, z18, painterPainterResource111115, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z2111111117 = z19;
                    z14 = z20;
                    z13 = z2111111117;
                    z15 = z2111111115;
                    z11 = z2111111116;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z9 = z4;
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i3 |= i19;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource111117 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource111118 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl1110 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z2111111118 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance119 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance119 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z2111111119 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1110, painterPainterResource111118, z18, painterPainterResource111117, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z21111111110 = z19;
                    z14 = z20;
                    z13 = z21111111110;
                    z15 = z2111111118;
                    z11 = z2111111119;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i18;
            }
            i14 = i3;
            if ((i3 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                } else {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                }
                if (z18) {
                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                } else {
                    i17 = R.drawable.ic_nav_home;
                }
                final Painter painterPainterResource111119 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                final Painter painterPainterResource1111110 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                if (z21) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                final float fM9424constructorimpl1111 = Dp.m9424constructorimpl(23.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z21111111111 = z21;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                boolean zChangedInstance1110 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((234881024 & i16) == 67108864) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zChangedInstance1110 | z22;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z23) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                boolean z21111111112 = z17;
                composer2 = composerStartRestartGroup;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1111, painterPainterResource1111110, z18, painterPainterResource111119, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                boolean z21111111113 = z19;
                z14 = z20;
                z13 = z21111111113;
                z15 = z21111111111;
                z11 = z21111111112;
                z12 = z18;
                function4 = function3;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z11 = z5;
                function4 = function3;
                z12 = z6;
                z13 = z7;
                z14 = z8;
                z15 = z9;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z8 = z3;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                z9 = z4;
                if (composerStartRestartGroup.changed(z9)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i3 |= i19;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                        i18 = 67108864;
                    } else {
                        i18 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i18;
                }
                i14 = i3;
                if ((i3 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                    if ((i & 1) != 0) {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    } else {
                        if (i20 != 0) {
                            z6 = false;
                        }
                        if (i4 != 0) {
                            z7 = false;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        }
                        if (i8 != 0) {
                            z9 = false;
                        }
                        if (i10 != 0) {
                            z16 = false;
                        } else {
                            z16 = z5;
                        }
                        if ((i2 & 64) != 0) {
                            fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                            i15 = i14 & (-3670017);
                        } else {
                            fDimensionResource = f;
                            i15 = i14;
                        }
                        if (i12 != 0) {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                            function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                        } else {
                            z17 = z16;
                            f3 = fDimensionResource;
                            z18 = z6;
                        }
                        z19 = z7;
                        z20 = z8;
                        z21 = z9;
                        i16 = i15;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                    }
                    if (z18) {
                        i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                    } else {
                        i17 = R.drawable.ic_nav_home;
                    }
                    final Painter painterPainterResource1111111 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                    final Painter painterPainterResource1111112 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                    if (z21) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f3;
                    }
                    final float fM9424constructorimpl1112 = Dp.m9424constructorimpl(23.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z21111111114 = z21;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                    boolean zChangedInstance1111 = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((234881024 & i16) == 67108864) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zChangedInstance1111 | z22;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z23) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    boolean z21111111115 = z17;
                    composer2 = composerStartRestartGroup;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1112, painterPainterResource1111112, z18, painterPainterResource1111111, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    boolean z21111111116 = z19;
                    z14 = z20;
                    z13 = z21111111116;
                    z15 = z21111111114;
                    z11 = z21111111115;
                    z12 = z18;
                    function4 = function3;
                    f2 = f3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z11 = z5;
                    function4 = function3;
                    z12 = z6;
                    z13 = z7;
                    z14 = z8;
                    z15 = z9;
                    f2 = f;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i18;
            }
            i14 = i3;
            if ((i3 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                } else {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                }
                if (z18) {
                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                } else {
                    i17 = R.drawable.ic_nav_home;
                }
                final Painter painterPainterResource1111113 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                final Painter painterPainterResource1111114 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                if (z21) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                final float fM9424constructorimpl1113 = Dp.m9424constructorimpl(23.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z21111111117 = z21;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                boolean zChangedInstance1112 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((234881024 & i16) == 67108864) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zChangedInstance1112 | z22;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z23) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                boolean z21111111118 = z17;
                composer2 = composerStartRestartGroup;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1113, painterPainterResource1111114, z18, painterPainterResource1111113, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                boolean z21111111119 = z19;
                z14 = z20;
                z13 = z21111111119;
                z15 = z21111111117;
                z11 = z21111111118;
                z12 = z18;
                function4 = function3;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z11 = z5;
                function4 = function3;
                z12 = z6;
                z13 = z7;
                z14 = z8;
                z15 = z9;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z9 = z4;
        i10 = i2 & 32;
        if (i10 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(z5)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i3 |= i11;
        }
        if ((i & 1572864) != 0) {
            if ((i2 & 64) == 0) {
                i19 = 524288;
            } else {
                i19 = 524288;
            }
            i3 |= i19;
        }
        i12 = i2 & 128;
        if (i12 != 0) {
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                    i18 = 67108864;
                } else {
                    i18 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i18;
            }
            i14 = i3;
            if ((i3 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                } else {
                    if (i20 != 0) {
                        z6 = false;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    }
                    if (i8 != 0) {
                        z9 = false;
                    }
                    if (i10 != 0) {
                        z16 = false;
                    } else {
                        z16 = z5;
                    }
                    if ((i2 & 64) != 0) {
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        i15 = i14 & (-3670017);
                    } else {
                        fDimensionResource = f;
                        i15 = i14;
                    }
                    if (i12 != 0) {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                        function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                    } else {
                        z17 = z16;
                        f3 = fDimensionResource;
                        z18 = z6;
                    }
                    z19 = z7;
                    z20 = z8;
                    z21 = z9;
                    i16 = i15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
                }
                if (z18) {
                    i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
                } else {
                    i17 = R.drawable.ic_nav_home;
                }
                final Painter painterPainterResource1111115 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
                final Painter painterPainterResource1111116 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
                if (z21) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                final float fM9424constructorimpl1114 = Dp.m9424constructorimpl(23.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z211111111110 = z21;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
                boolean zChangedInstance1113 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((234881024 & i16) == 67108864) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zChangedInstance1113 | z22;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z23) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                boolean z211111111111 = z17;
                composer2 = composerStartRestartGroup;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1114, painterPainterResource1111116, z18, painterPainterResource1111115, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                boolean z211111111112 = z19;
                z14 = z20;
                z13 = z211111111112;
                z15 = z211111111110;
                z11 = z211111111111;
                z12 = z18;
                function4 = function3;
                f2 = f3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z11 = z5;
                function4 = function3;
                z12 = z6;
                z13 = z7;
                z14 = z8;
                z15 = z9;
                f2 = f;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(onCloseOrBackPressed)) {
                i18 = 67108864;
            } else {
                i18 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i3 |= i18;
        }
        i14 = i3;
        if ((i3 & 38347923) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z10, i14 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2065L46,50@2160L407");
            if ((i & 1) != 0) {
                if (i20 != 0) {
                    z6 = false;
                }
                if (i4 != 0) {
                    z7 = false;
                }
                if (i6 != 0) {
                    z8 = false;
                }
                if (i8 != 0) {
                    z9 = false;
                }
                if (i10 != 0) {
                    z16 = false;
                } else {
                    z16 = z5;
                }
                if ((i2 & 64) != 0) {
                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                    i15 = i14 & (-3670017);
                } else {
                    fDimensionResource = f;
                    i15 = i14;
                }
                if (i12 != 0) {
                    z17 = z16;
                    f3 = fDimensionResource;
                    z18 = z6;
                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                } else {
                    z17 = z16;
                    f3 = fDimensionResource;
                    z18 = z6;
                }
                z19 = z7;
                z20 = z8;
                z21 = z9;
                i16 = i15;
            } else {
                if (i20 != 0) {
                    z6 = false;
                }
                if (i4 != 0) {
                    z7 = false;
                }
                if (i6 != 0) {
                    z8 = false;
                }
                if (i8 != 0) {
                    z9 = false;
                }
                if (i10 != 0) {
                    z16 = false;
                } else {
                    z16 = z5;
                }
                if ((i2 & 64) != 0) {
                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                    i15 = i14 & (-3670017);
                } else {
                    fDimensionResource = f;
                    i15 = i14;
                }
                if (i12 != 0) {
                    z17 = z16;
                    f3 = fDimensionResource;
                    z18 = z6;
                    function3 = ComposableLambdaKt.rememberComposableLambda(-27690997, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$0(z7, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                } else {
                    z17 = z16;
                    f3 = fDimensionResource;
                    z18 = z6;
                }
                z19 = z7;
                z20 = z8;
                z21 = z9;
                i16 = i15;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(183809732, i16, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView (CCCNavigationHeaderView.kt:64)");
            }
            if (z18) {
                i17 = com.cccis.framework.ui.R.drawable.ic_close_white;
            } else {
                i17 = R.drawable.ic_nav_home;
            }
            final Painter painterPainterResource1111117 = PainterResources_androidKt.painterResource(i17, composerStartRestartGroup, 0);
            final Painter painterPainterResource1111118 = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composerStartRestartGroup, 0);
            if (z21) {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl = f3;
            }
            final float fM9424constructorimpl1115 = Dp.m9424constructorimpl(23.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z211111111113 = z21;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 547530703, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
            boolean zChangedInstance1114 = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((234881024 & i16) == 67108864) {
                z22 = true;
            } else {
                z22 = false;
            }
            z23 = zChangedInstance1114 | z22;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z23) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$1$0(coroutineScope, onCloseOrBackPressed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
            boolean z211111111114 = z17;
            composer2 = composerStartRestartGroup;
            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-1518381176, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$2(z17, z19, title, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(2055666698, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3(z20, z19, onCloseOrBackPressed, fM9424constructorimpl1115, painterPainterResource1111118, z18, painterPainterResource1111117, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), function3, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fM9424constructorimpl, composer2, ((i16 >> 12) & 7168) | 221622, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            boolean z211111111115 = z19;
            z14 = z20;
            z13 = z211111111115;
            z15 = z211111111113;
            z11 = z211111111114;
            z12 = z18;
            function4 = function3;
            f2 = f3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z11 = z5;
            function4 = function3;
            z12 = z6;
            z13 = z7;
            z14 = z8;
            z15 = z9;
            f2 = f;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$4(title, z12, z13, z14, z15, z11, f2, function4, onCloseOrBackPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCNavigationHeaderView_V_95POc$lambda$1$0(CoroutineScope coroutineScope, Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCNavigationHeaderViewKt$CCCNavigationHeaderView$2$1$1(function0, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit CCCNavigationHeaderView_V_95POc$lambda$2(boolean z, boolean z2, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3087L723:CCCNavigationHeaderView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1518381176, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView.<anonymous> (CCCNavigationHeaderView.kt:80)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1879608082, "C81@3181L615:CCCNavigationHeaderView.kt#odpykx");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m2043absolutePaddingqDBjuR0$default(OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, (!z || z2) ? Dp.m9424constructorimpl(0.0f) : Dp.m9424constructorimpl(-16.0f), 0.0f, 2, null), 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), 0.0f, 1, null);
            long primaryText = ColorKt.getPrimaryText();
            long sp = TextUnitKt.getSp(20);
            TextAlign.Companion companion = TextAlign.INSTANCE;
            TextKt.m3238Text4IGK_g(str, modifierFillMaxWidth$default, primaryText, sp, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(z ? companion.m9277getCentere0LSkKk() : companion.m9282getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 3120, 120272);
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
    public static final Unit CCCNavigationHeaderView_V_95POc$lambda$3$0(boolean z, float f, Painter painter, boolean z2, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C99@3981L893:CCCNavigationHeaderView.kt#odpykx");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-455003007, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView.<anonymous>.<anonymous> (CCCNavigationHeaderView.kt:99)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(z ? 0.0f : 12.0f), 0.0f, 0.0f, 0.0f, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1771057259, "C:CCCNavigationHeaderView.kt#odpykx");
            if (z) {
                composer2.startReplaceGroup(1771097558);
                ComposerKt.sourceInformation(composer2, "102@4215L263");
                IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f), f), ColorKt.getGrey46(), composer2, Painter.$stable | 3504, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1771376093);
                composer2.endReplaceGroup();
            }
            if (z2) {
                composer2.startReplaceGroup(1771463916);
                ComposerKt.sourceInformation(composer2, "111@4585L241");
                TextKt.m3238Text4IGK_g("BACK", (Modifier) null, ColorKt.getPrimaryBlue(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131026);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1771721309);
                composer2.endReplaceGroup();
            }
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

    static final Unit CCCNavigationHeaderView_V_95POc$lambda$3(final boolean z, final boolean z2, Function0 function0, final float f, final Painter painter, final boolean z3, final Painter painter2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCNavigationHeaderView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2055666698, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView.<anonymous> (CCCNavigationHeaderView.kt:97)");
            }
            if (z || z2) {
                composer.startReplaceGroup(-1571982094);
                ComposerKt.sourceInformation(composer, "98@3959L933,98@3926L966");
                IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-455003007, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3$0(z, f, painter, z2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 24576, 14);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1571004478);
                ComposerKt.sourceInformation(composer, "122@4979L325,121@4930L374");
                IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(944870730, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCNavigationHeaderViewKt.CCCNavigationHeaderView_V_95POc$lambda$3$1(z3, f, painter2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 24576, 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCNavigationHeaderView_V_95POc$lambda$3$1(boolean z, float f, Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@5001L285:CCCNavigationHeaderView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(944870730, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderView.<anonymous>.<anonymous> (CCCNavigationHeaderView.kt:123)");
            }
            IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f), f), z ? ColorKt.getGrey38() : ColorKt.getPrimaryBlue(), composer, Painter.$stable | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PreviewNavigationHeader(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(525127857);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewNavigationHeader)144@5600L335:CCCNavigationHeaderView.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(525127857, i, -1, "com.cccis.cccone.app.ui.compose.component.PreviewNavigationHeader (CCCNavigationHeaderView.kt:143)");
            }
            SurfaceKt.m4154SurfaceT9BRK9s(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$CCCNavigationHeaderViewKt.INSTANCE.getLambda$598934412$androidApp(), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCNavigationHeaderViewKt.PreviewNavigationHeader$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
