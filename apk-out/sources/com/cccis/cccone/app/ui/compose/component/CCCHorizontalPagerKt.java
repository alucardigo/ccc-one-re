package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a³\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u001b¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2 = {"CCCHorizontalPager", "", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "userScrollEnabled", "", "showPageIndexIndicator", "indicatorPlacement", "Lcom/cccis/cccone/app/ui/compose/component/CCCHorizontalPagerIndicatorPlacement;", "indicatorModifier", "indicatorDotSize", "Landroidx/compose/ui/unit/Dp;", "indicatorDotSpacing", "indicatorColor", "Landroidx/compose/ui/graphics/Color;", "selectedIndicatorAlpha", "", "unselectedIndicatorAlpha", "indicatorAnimationDurationMillis", "", "indicatorContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "CCCHorizontalPager-yxae9cw", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;ZZLcom/cccis/cccone/app/ui/compose/component/CCCHorizontalPagerIndicatorPlacement;Landroidx/compose/ui/Modifier;FFJFFILandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "androidApp", "currentPageIndex", "animatedAlpha"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCHorizontalPagerKt {

    /* JADX INFO: compiled from: CCCHorizontalPager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CCCHorizontalPagerIndicatorPlacement.values().length];
            try {
                iArr[CCCHorizontalPagerIndicatorPlacement.BelowPager.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CCCHorizontalPagerIndicatorPlacement.OverlayBottomCenter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit CCCHorizontalPager_yxae9cw$lambda$3(PagerState pagerState, Modifier modifier, boolean z, boolean z2, CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement, Modifier modifier2, float f, float f2, long j, float f3, float f4, int i, PaddingValues paddingValues, Function4 function4, int i2, int i3, int i4, Composer composer, int i5) {
        m10654CCCHorizontalPageryxae9cw(pagerState, modifier, z, z2, cCCHorizontalPagerIndicatorPlacement, modifier2, f, f2, j, f3, f4, i, paddingValues, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:102:0x013a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:116:0x016c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0171  */
    /* JADX WARN: Code duplicated, block: B:121:0x017b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0180  */
    /* JADX WARN: Code duplicated, block: B:124:0x0184  */
    /* JADX WARN: Code duplicated, block: B:126:0x018e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0200  */
    /* JADX WARN: Code duplicated, block: B:166:0x0204  */
    /* JADX WARN: Code duplicated, block: B:167:0x0209  */
    /* JADX WARN: Code duplicated, block: B:169:0x020d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0213  */
    /* JADX WARN: Code duplicated, block: B:173:0x0218  */
    /* JADX WARN: Code duplicated, block: B:174:0x021f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0223  */
    /* JADX WARN: Code duplicated, block: B:177:0x022a  */
    /* JADX WARN: Code duplicated, block: B:179:0x022e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0237  */
    /* JADX WARN: Code duplicated, block: B:182:0x023b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:185:0x0244  */
    /* JADX WARN: Code duplicated, block: B:186:0x024a  */
    /* JADX WARN: Code duplicated, block: B:188:0x024e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0253  */
    /* JADX WARN: Code duplicated, block: B:191:0x0257  */
    /* JADX WARN: Code duplicated, block: B:192:0x0263  */
    /* JADX WARN: Code duplicated, block: B:195:0x026b  */
    /* JADX WARN: Code duplicated, block: B:198:0x027d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0280  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:205:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:208:0x03be  */
    /* JADX WARN: Code duplicated, block: B:210:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:212:0x0438  */
    /* JADX WARN: Code duplicated, block: B:215:0x0444  */
    /* JADX WARN: Code duplicated, block: B:216:0x0448  */
    /* JADX WARN: Code duplicated, block: B:220:0x050d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0521  */
    /* JADX WARN: Code duplicated, block: B:225:0x053e  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:89:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x0122  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    /* JADX INFO: renamed from: CCCHorizontalPager-yxae9cw, reason: not valid java name */
    public static final void m10654CCCHorizontalPageryxae9cw(final PagerState pagerState, Modifier modifier, boolean z, boolean z2, CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement, Modifier modifier2, float f, float f2, long j, float f3, float f4, int i, PaddingValues paddingValues, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> pageContent, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier3;
        int i6;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        int iOrdinal;
        int i11;
        int i12;
        Modifier modifier4;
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
        boolean z5;
        final CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement2;
        final float f5;
        final float f6;
        final int i31;
        final boolean z6;
        final boolean z7;
        final Modifier modifier5;
        final Modifier modifier6;
        final float f7;
        final long j2;
        final float f8;
        final PaddingValues paddingValues2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        boolean z8;
        boolean z9;
        CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement3;
        Modifier modifier7;
        float fM9424constructorimpl;
        float fM9424constructorimpl2;
        long jM6624getWhite0d7_KjU;
        float f9;
        float f10;
        int i32;
        PaddingValues paddingValuesM2037PaddingValues0680j_4;
        int i33;
        Modifier modifier8;
        Function0<ComposeUiNode> constructor;
        Modifier modifier9;
        boolean z10;
        boolean z11;
        float f11;
        float f12;
        float f13;
        int i34;
        float f14;
        long j3;
        PaddingValues paddingValues3;
        Function0<ComposeUiNode> constructor2;
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(pageContent, "pageContent");
        Composer composerStartRestartGroup = composer.startRestartGroup(1616585601);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCHorizontalPager)N(pagerState,modifier,userScrollEnabled,showPageIndexIndicator,indicatorPlacement,indicatorModifier,indicatorDotSize:c#ui.unit.Dp,indicatorDotSpacing:c#ui.unit.Dp,indicatorColor:c#ui.graphics.Color,selectedIndicatorAlpha,unselectedIndicatorAlpha,indicatorAnimationDurationMillis,indicatorContentPadding,pageContent):CCCHorizontalPager.kt#odpykx");
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i35 = i4 & 2;
        if (i35 == 0) {
            if ((i2 & 48) == 0) {
                modifier3 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier3) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i2 & 384) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i2 & 3072) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        i5 |= 24576;
                    } else if ((i2 & 24576) == 0) {
                        if (cCCHorizontalPagerIndicatorPlacement == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                        }
                        if (composerStartRestartGroup.changed(iOrdinal)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        modifier4 = modifier2;
                    } else {
                        modifier4 = modifier2;
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changed(modifier4)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 128;
                    if (i16 != 0) {
                        i5 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 256;
                    if (i18 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(j)) {
                                i19 = 67108864;
                            } else {
                                i19 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i5 |= i19;
                        }
                        i20 = i4 & 512;
                        if (i20 != 0) {
                            if ((i2 & 805306368) == 0) {
                                if (composerStartRestartGroup.changed(f3)) {
                                    i21 = GroupFlagsKt.HasMovableContentFlag;
                                } else {
                                    i21 = 268435456;
                                }
                                i5 |= i21;
                            }
                            i22 = i4 & 1024;
                            if (i22 != 0) {
                                i23 = i3 | 6;
                            } else if ((i3 & 6) == 0) {
                                if (composerStartRestartGroup.changed(f4)) {
                                    i24 = 4;
                                } else {
                                    i24 = 2;
                                }
                                i23 = i3 | i24;
                            } else {
                                i23 = i3;
                            }
                            i25 = i4 & 2048;
                            if (i25 != 0) {
                                i23 |= 48;
                            } else if ((i3 & 48) != 0) {
                                if (composerStartRestartGroup.changed(i)) {
                                    i26 = 32;
                                } else {
                                    i26 = 16;
                                }
                                i23 |= i26;
                            }
                            i27 = i23;
                            i28 = i4 & 4096;
                            if (i28 != 0) {
                                i29 = i27 | 384;
                            } else if ((i3 & 384) == 0) {
                                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                            } else {
                                i29 = i27;
                            }
                            if ((i3 & 3072) == 0) {
                                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                            }
                            i30 = i29;
                            if ((i5 & 306783379) == 306783378 || (i30 & 1171) != 1170) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                                if (i35 != 0) {
                                    companion = Modifier.INSTANCE;
                                } else {
                                    companion = modifier3;
                                }
                                if (i6 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = z3;
                                }
                                if (i8 != 0) {
                                    z9 = true;
                                } else {
                                    z9 = z4;
                                }
                                if (i10 != 0) {
                                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                                } else {
                                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                                }
                                if (i12 != 0) {
                                    modifier7 = Modifier.INSTANCE;
                                } else {
                                    modifier7 = modifier4;
                                }
                                if (i14 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                                } else {
                                    fM9424constructorimpl = f;
                                }
                                if (i16 != 0) {
                                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                                } else {
                                    fM9424constructorimpl2 = f2;
                                }
                                if (i18 != 0) {
                                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                                } else {
                                    jM6624getWhite0d7_KjU = j;
                                }
                                if (i20 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f3;
                                }
                                if (i22 != 0) {
                                    f10 = 0.4f;
                                } else {
                                    f10 = f4;
                                }
                                if (i25 != 0) {
                                    i32 = 300;
                                } else {
                                    i32 = i;
                                }
                                if (i28 != 0) {
                                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                                } else {
                                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                                }
                                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                                if (i33 != 1) {
                                    Modifier modifier10 = companion;
                                    boolean z12 = z8;
                                    modifier8 = modifier7;
                                    float f15 = fM9424constructorimpl;
                                    float f16 = fM9424constructorimpl2;
                                    float f17 = f9;
                                    long j4 = jM6624getWhite0d7_KjU;
                                    float f18 = f10;
                                    int i36 = i32;
                                    PaddingValues paddingValues4 = paddingValuesM2037PaddingValues0680j_4;
                                    composerStartRestartGroup.startReplaceGroup(237637916);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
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
                                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier10, null, null, 0, 0.0f, null, null, z12, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                    modifier9 = modifier10;
                                    z10 = z12;
                                    int i37 = (i5 >> 15) & 14;
                                    z11 = z9;
                                    f11 = f16;
                                    f12 = f17;
                                    f13 = f18;
                                    i34 = i36;
                                    f14 = f15;
                                    j3 = j4;
                                    paddingValues3 = paddingValues4;
                                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i37, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endReplaceGroup();
                                    Unit unit = Unit.INSTANCE;
                                } else {
                                    if (i33 == 2) {
                                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                                        composerStartRestartGroup.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    composerStartRestartGroup.startReplaceGroup(238126166);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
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
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                    Modifier modifier11 = companion;
                                    modifier8 = modifier7;
                                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                    modifier9 = modifier11;
                                    z10 = z8;
                                    f14 = fM9424constructorimpl;
                                    f11 = fM9424constructorimpl2;
                                    j3 = jM6624getWhite0d7_KjU;
                                    f12 = f9;
                                    f13 = f10;
                                    i34 = i32;
                                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                    z11 = z9;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                f5 = f11;
                                modifier5 = modifier9;
                                paddingValues2 = paddingValues3;
                                j2 = j3;
                                f6 = f12;
                                f8 = f13;
                                i31 = i34;
                                f7 = f14;
                                z6 = z10;
                                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                                modifier6 = modifier8;
                                z7 = z11;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                                f5 = f2;
                                f6 = f3;
                                i31 = i;
                                z6 = z3;
                                z7 = z4;
                                modifier5 = modifier3;
                                modifier6 = modifier4;
                                f7 = f;
                                j2 = j;
                                f8 = f4;
                                paddingValues2 = paddingValues;
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i5 |= 805306368;
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) != 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            i29 = i27 | 384;
                        } else if ((i3 & 384) == 0) {
                            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                        } else {
                            i29 = i27;
                        }
                        if ((i3 & 3072) == 0) {
                            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                        }
                        i30 = i29;
                        if ((i5 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                            if (i35 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier3;
                            }
                            if (i6 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if (i8 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            if (i10 != 0) {
                                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                            } else {
                                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                            }
                            if (i12 != 0) {
                                modifier7 = Modifier.INSTANCE;
                            } else {
                                modifier7 = modifier4;
                            }
                            if (i14 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i16 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i18 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j;
                            }
                            if (i20 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f3;
                            }
                            if (i22 != 0) {
                                f10 = 0.4f;
                            } else {
                                f10 = f4;
                            }
                            if (i25 != 0) {
                                i32 = 300;
                            } else {
                                i32 = i;
                            }
                            if (i28 != 0) {
                                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                            } else {
                                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                            }
                            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                            if (i33 != 1) {
                                Modifier modifier12 = companion;
                                boolean z13 = z8;
                                modifier8 = modifier7;
                                float f19 = fM9424constructorimpl;
                                float f110 = fM9424constructorimpl2;
                                float f111 = f9;
                                long j5 = jM6624getWhite0d7_KjU;
                                float f112 = f10;
                                int i38 = i32;
                                PaddingValues paddingValues5 = paddingValuesM2037PaddingValues0680j_4;
                                composerStartRestartGroup.startReplaceGroup(237637916);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion4 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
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
                                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier12, null, null, 0, 0.0f, null, null, z13, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier12;
                                z10 = z13;
                                int i39 = (i5 >> 15) & 14;
                                z11 = z9;
                                f11 = f110;
                                f12 = f111;
                                f13 = f112;
                                i34 = i38;
                                f14 = f19;
                                j3 = j5;
                                paddingValues3 = paddingValues5;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i39, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit3 = Unit.INSTANCE;
                            } else {
                                if (i33 == 2) {
                                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                                    composerStartRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composerStartRestartGroup.startReplaceGroup(238126166);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier.Companion companion5 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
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
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                Modifier modifier13 = companion;
                                modifier8 = modifier7;
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier13, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier13;
                                z10 = z8;
                                f14 = fM9424constructorimpl;
                                f11 = fM9424constructorimpl2;
                                j3 = jM6624getWhite0d7_KjU;
                                f12 = f9;
                                f13 = f10;
                                i34 = i32;
                                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance2.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit4 = Unit.INSTANCE;
                                z11 = z9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f11;
                            modifier5 = modifier9;
                            paddingValues2 = paddingValues3;
                            j2 = j3;
                            f6 = f12;
                            f8 = f13;
                            i31 = i34;
                            f7 = f14;
                            z6 = z10;
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                            modifier6 = modifier8;
                            z7 = z11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                            f5 = f2;
                            f6 = f3;
                            i31 = i;
                            z6 = z3;
                            z7 = z4;
                            modifier5 = modifier3;
                            modifier6 = modifier4;
                            f7 = f;
                            j2 = j;
                            f8 = f4;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(f3)) {
                                i21 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i21 = 268435456;
                            }
                            i5 |= i21;
                        }
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) != 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            i29 = i27 | 384;
                        } else if ((i3 & 384) == 0) {
                            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                        } else {
                            i29 = i27;
                        }
                        if ((i3 & 3072) == 0) {
                            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                        }
                        i30 = i29;
                        if ((i5 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                            if (i35 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier3;
                            }
                            if (i6 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if (i8 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            if (i10 != 0) {
                                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                            } else {
                                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                            }
                            if (i12 != 0) {
                                modifier7 = Modifier.INSTANCE;
                            } else {
                                modifier7 = modifier4;
                            }
                            if (i14 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i16 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i18 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j;
                            }
                            if (i20 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f3;
                            }
                            if (i22 != 0) {
                                f10 = 0.4f;
                            } else {
                                f10 = f4;
                            }
                            if (i25 != 0) {
                                i32 = 300;
                            } else {
                                i32 = i;
                            }
                            if (i28 != 0) {
                                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                            } else {
                                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                            }
                            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                            if (i33 != 1) {
                                Modifier modifier14 = companion;
                                boolean z14 = z8;
                                modifier8 = modifier7;
                                float f113 = fM9424constructorimpl;
                                float f114 = fM9424constructorimpl2;
                                float f115 = f9;
                                long j6 = jM6624getWhite0d7_KjU;
                                float f116 = f10;
                                int i310 = i32;
                                PaddingValues paddingValues6 = paddingValuesM2037PaddingValues0680j_4;
                                composerStartRestartGroup.startReplaceGroup(237637916);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion6 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, composerStartRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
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
                                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier14, null, null, 0, 0.0f, null, null, z14, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier14;
                                z10 = z14;
                                int i311 = (i5 >> 15) & 14;
                                z11 = z9;
                                f11 = f114;
                                f12 = f115;
                                f13 = f116;
                                i34 = i310;
                                f14 = f113;
                                j3 = j6;
                                paddingValues3 = paddingValues6;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit5 = Unit.INSTANCE;
                            } else {
                                if (i33 == 2) {
                                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                                    composerStartRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composerStartRestartGroup.startReplaceGroup(238126166);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier.Companion companion7 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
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
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                Modifier modifier15 = companion;
                                modifier8 = modifier7;
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier15, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier15;
                                z10 = z8;
                                f14 = fM9424constructorimpl;
                                f11 = fM9424constructorimpl2;
                                j3 = jM6624getWhite0d7_KjU;
                                f12 = f9;
                                f13 = f10;
                                i34 = i32;
                                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance3.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit6 = Unit.INSTANCE;
                                z11 = z9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f11;
                            modifier5 = modifier9;
                            paddingValues2 = paddingValues3;
                            j2 = j3;
                            f6 = f12;
                            f8 = f13;
                            i31 = i34;
                            f7 = f14;
                            z6 = z10;
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                            modifier6 = modifier8;
                            z7 = z11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                            f5 = f2;
                            f6 = f3;
                            i31 = i;
                            z6 = z3;
                            z7 = z4;
                            modifier5 = modifier3;
                            modifier6 = modifier4;
                            f7 = f;
                            j2 = j;
                            f8 = f4;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 805306368;
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier16 = companion;
                            boolean z15 = z8;
                            modifier8 = modifier7;
                            float f117 = fM9424constructorimpl;
                            float f118 = fM9424constructorimpl2;
                            float f119 = f9;
                            long j7 = jM6624getWhite0d7_KjU;
                            float f1110 = f10;
                            int i312 = i32;
                            PaddingValues paddingValues7 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion8 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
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
                            Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier16, null, null, 0, 0.0f, null, null, z15, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier16;
                            z10 = z15;
                            int i313 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f118;
                            f12 = f119;
                            f13 = f1110;
                            i34 = i312;
                            f14 = f117;
                            j3 = j7;
                            paddingValues3 = paddingValues7;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i313, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit7 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion9 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion9);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier17 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier17, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier17;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance4.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit8 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 3072;
                z4 = z2;
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    if (cCCHorizontalPagerIndicatorPlacement == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                    }
                    if (composerStartRestartGroup.changed(iOrdinal)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier4 = modifier2;
                } else {
                    modifier4 = modifier2;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(j)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(f3)) {
                                i21 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i21 = 268435456;
                            }
                            i5 |= i21;
                        }
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) != 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            i29 = i27 | 384;
                        } else if ((i3 & 384) == 0) {
                            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                        } else {
                            i29 = i27;
                        }
                        if ((i3 & 3072) == 0) {
                            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                        }
                        i30 = i29;
                        if ((i5 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                            if (i35 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier3;
                            }
                            if (i6 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if (i8 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            if (i10 != 0) {
                                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                            } else {
                                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                            }
                            if (i12 != 0) {
                                modifier7 = Modifier.INSTANCE;
                            } else {
                                modifier7 = modifier4;
                            }
                            if (i14 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i16 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i18 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j;
                            }
                            if (i20 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f3;
                            }
                            if (i22 != 0) {
                                f10 = 0.4f;
                            } else {
                                f10 = f4;
                            }
                            if (i25 != 0) {
                                i32 = 300;
                            } else {
                                i32 = i;
                            }
                            if (i28 != 0) {
                                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                            } else {
                                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                            }
                            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                            if (i33 != 1) {
                                Modifier modifier18 = companion;
                                boolean z16 = z8;
                                modifier8 = modifier7;
                                float f1111 = fM9424constructorimpl;
                                float f1112 = fM9424constructorimpl2;
                                float f1113 = f9;
                                long j8 = jM6624getWhite0d7_KjU;
                                float f1114 = f10;
                                int i314 = i32;
                                PaddingValues paddingValues8 = paddingValuesM2037PaddingValues0680j_4;
                                composerStartRestartGroup.startReplaceGroup(237637916);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                Alignment.Horizontal centerHorizontally5 = Alignment.INSTANCE.getCenterHorizontally();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion10 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally5, composerStartRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion10);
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
                                Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier18, null, null, 0, 0.0f, null, null, z16, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier18;
                                z10 = z16;
                                int i315 = (i5 >> 15) & 14;
                                z11 = z9;
                                f11 = f1112;
                                f12 = f1113;
                                f13 = f1114;
                                i34 = i314;
                                f14 = f1111;
                                j3 = j8;
                                paddingValues3 = paddingValues8;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i315, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit9 = Unit.INSTANCE;
                            } else {
                                if (i33 == 2) {
                                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                                    composerStartRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composerStartRestartGroup.startReplaceGroup(238126166);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier.Companion companion11 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11);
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
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                Modifier modifier19 = companion;
                                modifier8 = modifier7;
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier19, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier19;
                                z10 = z8;
                                f14 = fM9424constructorimpl;
                                f11 = fM9424constructorimpl2;
                                j3 = jM6624getWhite0d7_KjU;
                                f12 = f9;
                                f13 = f10;
                                i34 = i32;
                                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance5.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit10 = Unit.INSTANCE;
                                z11 = z9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f11;
                            modifier5 = modifier9;
                            paddingValues2 = paddingValues3;
                            j2 = j3;
                            f6 = f12;
                            f8 = f13;
                            i31 = i34;
                            f7 = f14;
                            z6 = z10;
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                            modifier6 = modifier8;
                            z7 = z11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                            f5 = f2;
                            f6 = f3;
                            i31 = i;
                            z6 = z3;
                            z7 = z4;
                            modifier5 = modifier3;
                            modifier6 = modifier4;
                            f7 = f;
                            j2 = j;
                            f8 = f4;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 805306368;
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier110 = companion;
                            boolean z17 = z8;
                            modifier8 = modifier7;
                            float f1115 = fM9424constructorimpl;
                            float f1116 = fM9424constructorimpl2;
                            float f1117 = f9;
                            long j9 = jM6624getWhite0d7_KjU;
                            float f1118 = f10;
                            int i316 = i32;
                            PaddingValues paddingValues9 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally6 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion12 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally6, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion12);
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
                            Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier110, null, null, 0, 0.0f, null, null, z17, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier110;
                            z10 = z17;
                            int i317 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f1116;
                            f12 = f1117;
                            f13 = f1118;
                            i34 = i316;
                            f14 = f1115;
                            j3 = j9;
                            paddingValues3 = paddingValues9;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i317, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit11 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion13 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion13);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier111 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier111;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance6.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit12 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier112 = companion;
                            boolean z18 = z8;
                            modifier8 = modifier7;
                            float f1119 = fM9424constructorimpl;
                            float f11110 = fM9424constructorimpl2;
                            float f11111 = f9;
                            long j10 = jM6624getWhite0d7_KjU;
                            float f11112 = f10;
                            int i318 = i32;
                            PaddingValues paddingValues10 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally7 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion14 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally7, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion14);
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
                            Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier112, null, null, 0, 0.0f, null, null, z18, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier112;
                            z10 = z18;
                            int i319 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f11110;
                            f12 = f11111;
                            f13 = f11112;
                            i34 = i318;
                            f14 = f1119;
                            j3 = j10;
                            paddingValues3 = paddingValues10;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i319, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit13 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion15 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion15);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier113 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier113;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance7.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit14 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier114 = companion;
                        boolean z19 = z8;
                        modifier8 = modifier7;
                        float f11113 = fM9424constructorimpl;
                        float f11114 = fM9424constructorimpl2;
                        float f11115 = f9;
                        long j11 = jM6624getWhite0d7_KjU;
                        float f11116 = f10;
                        int i3110 = i32;
                        PaddingValues paddingValues11 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally8 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion16 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally8, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion16);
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
                        Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier114, null, null, 0, 0.0f, null, null, z19, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier114;
                        z10 = z19;
                        int i3111 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f11114;
                        f12 = f11115;
                        f13 = f11116;
                        i34 = i3110;
                        f14 = f11113;
                        j3 = j11;
                        paddingValues3 = paddingValues11;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit15 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion17 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion17);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier115 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier115, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier115;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance8.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit16 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    if (cCCHorizontalPagerIndicatorPlacement == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                    }
                    if (composerStartRestartGroup.changed(iOrdinal)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier4 = modifier2;
                } else {
                    modifier4 = modifier2;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(j)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(f3)) {
                                i21 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i21 = 268435456;
                            }
                            i5 |= i21;
                        }
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) != 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            i29 = i27 | 384;
                        } else if ((i3 & 384) == 0) {
                            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                        } else {
                            i29 = i27;
                        }
                        if ((i3 & 3072) == 0) {
                            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                        }
                        i30 = i29;
                        if ((i5 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                            if (i35 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier3;
                            }
                            if (i6 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if (i8 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            if (i10 != 0) {
                                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                            } else {
                                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                            }
                            if (i12 != 0) {
                                modifier7 = Modifier.INSTANCE;
                            } else {
                                modifier7 = modifier4;
                            }
                            if (i14 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i16 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i18 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j;
                            }
                            if (i20 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f3;
                            }
                            if (i22 != 0) {
                                f10 = 0.4f;
                            } else {
                                f10 = f4;
                            }
                            if (i25 != 0) {
                                i32 = 300;
                            } else {
                                i32 = i;
                            }
                            if (i28 != 0) {
                                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                            } else {
                                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                            }
                            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                            if (i33 != 1) {
                                Modifier modifier116 = companion;
                                boolean z110 = z8;
                                modifier8 = modifier7;
                                float f11117 = fM9424constructorimpl;
                                float f11118 = fM9424constructorimpl2;
                                float f11119 = f9;
                                long j12 = jM6624getWhite0d7_KjU;
                                float f111110 = f10;
                                int i3112 = i32;
                                PaddingValues paddingValues12 = paddingValuesM2037PaddingValues0680j_4;
                                composerStartRestartGroup.startReplaceGroup(237637916);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                Alignment.Horizontal centerHorizontally9 = Alignment.INSTANCE.getCenterHorizontally();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion18 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally9, composerStartRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion18);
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
                                Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier116, null, null, 0, 0.0f, null, null, z110, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier116;
                                z10 = z110;
                                int i3113 = (i5 >> 15) & 14;
                                z11 = z9;
                                f11 = f11118;
                                f12 = f11119;
                                f13 = f111110;
                                i34 = i3112;
                                f14 = f11117;
                                j3 = j12;
                                paddingValues3 = paddingValues12;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3113, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit17 = Unit.INSTANCE;
                            } else {
                                if (i33 == 2) {
                                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                                    composerStartRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composerStartRestartGroup.startReplaceGroup(238126166);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier.Companion companion19 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion19);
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
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                Modifier modifier117 = companion;
                                modifier8 = modifier7;
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier117, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier117;
                                z10 = z8;
                                f14 = fM9424constructorimpl;
                                f11 = fM9424constructorimpl2;
                                j3 = jM6624getWhite0d7_KjU;
                                f12 = f9;
                                f13 = f10;
                                i34 = i32;
                                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance9.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit18 = Unit.INSTANCE;
                                z11 = z9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f11;
                            modifier5 = modifier9;
                            paddingValues2 = paddingValues3;
                            j2 = j3;
                            f6 = f12;
                            f8 = f13;
                            i31 = i34;
                            f7 = f14;
                            z6 = z10;
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                            modifier6 = modifier8;
                            z7 = z11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                            f5 = f2;
                            f6 = f3;
                            i31 = i;
                            z6 = z3;
                            z7 = z4;
                            modifier5 = modifier3;
                            modifier6 = modifier4;
                            f7 = f;
                            j2 = j;
                            f8 = f4;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 805306368;
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier118 = companion;
                            boolean z111 = z8;
                            modifier8 = modifier7;
                            float f111111 = fM9424constructorimpl;
                            float f111112 = fM9424constructorimpl2;
                            float f111113 = f9;
                            long j13 = jM6624getWhite0d7_KjU;
                            float f111114 = f10;
                            int i3114 = i32;
                            PaddingValues paddingValues13 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally10 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion110 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally10, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion110);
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
                            Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier118, null, null, 0, 0.0f, null, null, z111, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier118;
                            z10 = z111;
                            int i3115 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f111112;
                            f12 = f111113;
                            f13 = f111114;
                            i34 = i3114;
                            f14 = f111111;
                            j3 = j13;
                            paddingValues3 = paddingValues13;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3115, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit19 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion111 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier119 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier119, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier119;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance10.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit110 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier1110 = companion;
                            boolean z112 = z8;
                            modifier8 = modifier7;
                            float f111115 = fM9424constructorimpl;
                            float f111116 = fM9424constructorimpl2;
                            float f111117 = f9;
                            long j14 = jM6624getWhite0d7_KjU;
                            float f111118 = f10;
                            int i3116 = i32;
                            PaddingValues paddingValues14 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally11 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion112 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally11, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion112);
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
                            Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1110, null, null, 0, 0.0f, null, null, z112, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier1110;
                            z10 = z112;
                            int i3117 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f111116;
                            f12 = f111117;
                            f13 = f111118;
                            i34 = i3116;
                            f14 = f111115;
                            j3 = j14;
                            paddingValues3 = paddingValues14;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3117, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit111 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion113 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion113);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier1111 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier1111;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance11.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit112 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1112 = companion;
                        boolean z113 = z8;
                        modifier8 = modifier7;
                        float f111119 = fM9424constructorimpl;
                        float f1111110 = fM9424constructorimpl2;
                        float f1111111 = f9;
                        long j15 = jM6624getWhite0d7_KjU;
                        float f1111112 = f10;
                        int i3118 = i32;
                        PaddingValues paddingValues15 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally12 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion114 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally12, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion114);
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
                        Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1112, null, null, 0, 0.0f, null, null, z113, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1112;
                        z10 = z113;
                        int i3119 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f1111110;
                        f12 = f1111111;
                        f13 = f1111112;
                        i34 = i3118;
                        f14 = f111119;
                        j3 = j15;
                        paddingValues3 = paddingValues15;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3119, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit113 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion115 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion115);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1113 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1113;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance12.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit114 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z2;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (cCCHorizontalPagerIndicatorPlacement == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier4 = modifier2;
            } else {
                modifier4 = modifier2;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier1114 = companion;
                            boolean z114 = z8;
                            modifier8 = modifier7;
                            float f1111113 = fM9424constructorimpl;
                            float f1111114 = fM9424constructorimpl2;
                            float f1111115 = f9;
                            long j16 = jM6624getWhite0d7_KjU;
                            float f1111116 = f10;
                            int i31110 = i32;
                            PaddingValues paddingValues16 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally13 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion116 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally13, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion116);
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
                            Composer composerM5689constructorimpl115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl115, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl115, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl115, Integer.valueOf(iHashCode115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl115, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1114, null, null, 0, 0.0f, null, null, z114, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier1114;
                            z10 = z114;
                            int i31111 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f1111114;
                            f12 = f1111115;
                            f13 = f1111116;
                            i34 = i31110;
                            f14 = f1111113;
                            j3 = j16;
                            paddingValues3 = paddingValues16;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit115 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion117 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion117);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier1115 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1115, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier1115;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance13.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit116 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1116 = companion;
                        boolean z115 = z8;
                        modifier8 = modifier7;
                        float f1111117 = fM9424constructorimpl;
                        float f1111118 = fM9424constructorimpl2;
                        float f1111119 = f9;
                        long j17 = jM6624getWhite0d7_KjU;
                        float f11111110 = f10;
                        int i31112 = i32;
                        PaddingValues paddingValues17 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally14 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion118 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally14, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion118);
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
                        Composer composerM5689constructorimpl117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl117, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl117, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl117, Integer.valueOf(iHashCode117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl117, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1116, null, null, 0, 0.0f, null, null, z115, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1116;
                        z10 = z115;
                        int i31113 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f1111118;
                        f12 = f1111119;
                        f13 = f11111110;
                        i34 = i31112;
                        f14 = f1111117;
                        j3 = j17;
                        paddingValues3 = paddingValues17;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31113, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit117 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion119 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion119);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1117 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1117, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1117;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance14.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit118 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            i20 = i4 & 512;
            if (i20 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i21 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1118 = companion;
                        boolean z116 = z8;
                        modifier8 = modifier7;
                        float f11111111 = fM9424constructorimpl;
                        float f11111112 = fM9424constructorimpl2;
                        float f11111113 = f9;
                        long j18 = jM6624getWhite0d7_KjU;
                        float f11111114 = f10;
                        int i31114 = i32;
                        PaddingValues paddingValues18 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally15 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion1110 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally15, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1110);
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
                        Composer composerM5689constructorimpl119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl119, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl119, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl119, Integer.valueOf(iHashCode119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl119, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1118, null, null, 0, 0.0f, null, null, z116, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1118;
                        z10 = z116;
                        int i31115 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f11111112;
                        f12 = f11111113;
                        f13 = f11111114;
                        i34 = i31114;
                        f14 = f11111111;
                        j3 = j18;
                        paddingValues3 = paddingValues18;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31115, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit119 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion1111 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1119 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1119, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1119;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance15.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit1110 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                i29 = i27 | 384;
            } else if ((i3 & 384) == 0) {
                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
            } else {
                i29 = i27;
            }
            if ((i3 & 3072) == 0) {
                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
            }
            i30 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i35 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                } else {
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i12 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier4;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i18 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i20 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i22 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i25 != 0) {
                    i32 = 300;
                } else {
                    i32 = i;
                }
                if (i28 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                }
                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                if (i33 != 1) {
                    Modifier modifier11110 = companion;
                    boolean z117 = z8;
                    modifier8 = modifier7;
                    float f11111115 = fM9424constructorimpl;
                    float f11111116 = fM9424constructorimpl2;
                    float f11111117 = f9;
                    long j19 = jM6624getWhite0d7_KjU;
                    float f11111118 = f10;
                    int i31116 = i32;
                    PaddingValues paddingValues19 = paddingValuesM2037PaddingValues0680j_4;
                    composerStartRestartGroup.startReplaceGroup(237637916);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                    Alignment.Horizontal centerHorizontally16 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion1112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy16 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally16, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1112);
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
                    Composer composerM5689constructorimpl1111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111, measurePolicyColumnMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111, Integer.valueOf(iHashCode1111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11110, null, null, 0, 0.0f, null, null, z117, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier11110;
                    z10 = z117;
                    int i31117 = (i5 >> 15) & 14;
                    z11 = z9;
                    f11 = f11111116;
                    f12 = f11111117;
                    f13 = f11111118;
                    i34 = i31116;
                    f14 = f11111115;
                    j3 = j19;
                    paddingValues3 = paddingValues19;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31117, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1111 = Unit.INSTANCE;
                } else {
                    if (i33 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(238126166);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion1113 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1113);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                    Modifier modifier11111 = companion;
                    modifier8 = modifier7;
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier11111;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i34 = i32;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance16.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1112 = Unit.INSTANCE;
                    z11 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f11;
                modifier5 = modifier9;
                paddingValues2 = paddingValues3;
                j2 = j3;
                f6 = f12;
                f8 = f13;
                i31 = i34;
                f7 = f14;
                z6 = z10;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                modifier6 = modifier8;
                z7 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                f5 = f2;
                f6 = f3;
                i31 = i;
                z6 = z3;
                z7 = z4;
                modifier5 = modifier3;
                modifier6 = modifier4;
                f7 = f;
                j2 = j;
                f8 = f4;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier3 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i2 & 384) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    if (cCCHorizontalPagerIndicatorPlacement == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                    }
                    if (composerStartRestartGroup.changed(iOrdinal)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier4 = modifier2;
                } else {
                    modifier4 = modifier2;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(j)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(f3)) {
                                i21 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i21 = 268435456;
                            }
                            i5 |= i21;
                        }
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) != 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            i29 = i27 | 384;
                        } else if ((i3 & 384) == 0) {
                            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                        } else {
                            i29 = i27;
                        }
                        if ((i3 & 3072) == 0) {
                            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                        }
                        i30 = i29;
                        if ((i5 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                            if (i35 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier3;
                            }
                            if (i6 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if (i8 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            if (i10 != 0) {
                                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                            } else {
                                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                            }
                            if (i12 != 0) {
                                modifier7 = Modifier.INSTANCE;
                            } else {
                                modifier7 = modifier4;
                            }
                            if (i14 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl = f;
                            }
                            if (i16 != 0) {
                                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                            } else {
                                fM9424constructorimpl2 = f2;
                            }
                            if (i18 != 0) {
                                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                            } else {
                                jM6624getWhite0d7_KjU = j;
                            }
                            if (i20 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f3;
                            }
                            if (i22 != 0) {
                                f10 = 0.4f;
                            } else {
                                f10 = f4;
                            }
                            if (i25 != 0) {
                                i32 = 300;
                            } else {
                                i32 = i;
                            }
                            if (i28 != 0) {
                                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                            } else {
                                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                            }
                            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                            if (i33 != 1) {
                                Modifier modifier11112 = companion;
                                boolean z118 = z8;
                                modifier8 = modifier7;
                                float f11111119 = fM9424constructorimpl;
                                float f111111110 = fM9424constructorimpl2;
                                float f111111111 = f9;
                                long j110 = jM6624getWhite0d7_KjU;
                                float f111111112 = f10;
                                int i31118 = i32;
                                PaddingValues paddingValues110 = paddingValuesM2037PaddingValues0680j_4;
                                composerStartRestartGroup.startReplaceGroup(237637916);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                                Alignment.Horizontal centerHorizontally17 = Alignment.INSTANCE.getCenterHorizontally();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion1114 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy17 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally17, composerStartRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1114);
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
                                Composer composerM5689constructorimpl1113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl1113, measurePolicyColumnMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl1113, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl1113, Integer.valueOf(iHashCode1113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl1113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl1113, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11112, null, null, 0, 0.0f, null, null, z118, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier11112;
                                z10 = z118;
                                int i31119 = (i5 >> 15) & 14;
                                z11 = z9;
                                f11 = f111111110;
                                f12 = f111111111;
                                f13 = f111111112;
                                i34 = i31118;
                                f14 = f11111119;
                                j3 = j110;
                                paddingValues3 = paddingValues110;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31119, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit1113 = Unit.INSTANCE;
                            } else {
                                if (i33 == 2) {
                                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                                    composerStartRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composerStartRestartGroup.startReplaceGroup(238126166);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier.Companion companion1115 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1115);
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
                                Composer composerM5689constructorimpl1114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl1114, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl1114, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl1114, Integer.valueOf(iHashCode1114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl1114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl1114, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                                Modifier modifier11113 = companion;
                                modifier8 = modifier7;
                                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                                modifier9 = modifier11113;
                                z10 = z8;
                                f14 = fM9424constructorimpl;
                                f11 = fM9424constructorimpl2;
                                j3 = jM6624getWhite0d7_KjU;
                                f12 = f9;
                                f13 = f10;
                                i34 = i32;
                                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance17.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit1114 = Unit.INSTANCE;
                                z11 = z9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f11;
                            modifier5 = modifier9;
                            paddingValues2 = paddingValues3;
                            j2 = j3;
                            f6 = f12;
                            f8 = f13;
                            i31 = i34;
                            f7 = f14;
                            z6 = z10;
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                            modifier6 = modifier8;
                            z7 = z11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                            f5 = f2;
                            f6 = f3;
                            i31 = i;
                            z6 = z3;
                            z7 = z4;
                            modifier5 = modifier3;
                            modifier6 = modifier4;
                            f7 = f;
                            j2 = j;
                            f8 = f4;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 805306368;
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier11114 = companion;
                            boolean z119 = z8;
                            modifier8 = modifier7;
                            float f111111113 = fM9424constructorimpl;
                            float f111111114 = fM9424constructorimpl2;
                            float f111111115 = f9;
                            long j111 = jM6624getWhite0d7_KjU;
                            float f111111116 = f10;
                            int i311110 = i32;
                            PaddingValues paddingValues111 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally18 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion1116 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy18 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally18, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1116);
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
                            Composer composerM5689constructorimpl1115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1115, measurePolicyColumnMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1115, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1115, Integer.valueOf(iHashCode1115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1115, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11114, null, null, 0, 0.0f, null, null, z119, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier11114;
                            z10 = z119;
                            int i311111 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f111111114;
                            f12 = f111111115;
                            f13 = f111111116;
                            i34 = i311110;
                            f14 = f111111113;
                            j3 = j111;
                            paddingValues3 = paddingValues111;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311111, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit1115 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion1117 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1117);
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
                            Composer composerM5689constructorimpl1116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1116, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1116, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1116, Integer.valueOf(iHashCode1116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1116, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier11115 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11115, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier11115;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance18.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit1116 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier11116 = companion;
                            boolean z1110 = z8;
                            modifier8 = modifier7;
                            float f111111117 = fM9424constructorimpl;
                            float f111111118 = fM9424constructorimpl2;
                            float f111111119 = f9;
                            long j112 = jM6624getWhite0d7_KjU;
                            float f1111111110 = f10;
                            int i311112 = i32;
                            PaddingValues paddingValues112 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally19 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion1118 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy19 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally19, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1118);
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
                            Composer composerM5689constructorimpl1117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1117, measurePolicyColumnMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1117, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1117, Integer.valueOf(iHashCode1117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1117, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11116, null, null, 0, 0.0f, null, null, z1110, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier11116;
                            z10 = z1110;
                            int i311113 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f111111118;
                            f12 = f111111119;
                            f13 = f1111111110;
                            i34 = i311112;
                            f14 = f111111117;
                            j3 = j112;
                            paddingValues3 = paddingValues112;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311113, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit1117 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion1119 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1119);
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
                            Composer composerM5689constructorimpl1118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1118, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1118, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1118, Integer.valueOf(iHashCode1118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1118, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier11117 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11117, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier11117;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance19.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit1118 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier11118 = companion;
                        boolean z1111 = z8;
                        modifier8 = modifier7;
                        float f1111111111 = fM9424constructorimpl;
                        float f1111111112 = fM9424constructorimpl2;
                        float f1111111113 = f9;
                        long j113 = jM6624getWhite0d7_KjU;
                        float f1111111114 = f10;
                        int i311114 = i32;
                        PaddingValues paddingValues113 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally110 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion11110 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally110, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11110);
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
                        Composer composerM5689constructorimpl1119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1119, measurePolicyColumnMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1119, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1119, Integer.valueOf(iHashCode1119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1119, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11118, null, null, 0, 0.0f, null, null, z1111, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier11118;
                        z10 = z1111;
                        int i311115 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f1111111112;
                        f12 = f1111111113;
                        f13 = f1111111114;
                        i34 = i311114;
                        f14 = f1111111111;
                        j3 = j113;
                        paddingValues3 = paddingValues113;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311115, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit1119 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion11111 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11111);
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
                        Composer composerM5689constructorimpl11110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11110, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11110, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11110, Integer.valueOf(iHashCode11110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11110, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier11119 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11119, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier11119;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance110.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit11110 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z2;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (cCCHorizontalPagerIndicatorPlacement == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier4 = modifier2;
            } else {
                modifier4 = modifier2;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier111110 = companion;
                            boolean z1112 = z8;
                            modifier8 = modifier7;
                            float f1111111115 = fM9424constructorimpl;
                            float f1111111116 = fM9424constructorimpl2;
                            float f1111111117 = f9;
                            long j114 = jM6624getWhite0d7_KjU;
                            float f1111111118 = f10;
                            int i311116 = i32;
                            PaddingValues paddingValues114 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally111 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion11112 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy111 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally111, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11112);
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
                            Composer composerM5689constructorimpl11111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11111, measurePolicyColumnMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11111, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11111, Integer.valueOf(iHashCode11111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11111, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance111 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111110, null, null, 0, 0.0f, null, null, z1112, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier111110;
                            z10 = z1112;
                            int i311117 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f1111111116;
                            f12 = f1111111117;
                            f13 = f1111111118;
                            i34 = i311116;
                            f14 = f1111111115;
                            j3 = j114;
                            paddingValues3 = paddingValues114;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311117, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit11111 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion11113 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11113);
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
                            Composer composerM5689constructorimpl11112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11112, measurePolicyMaybeCachedBoxMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11112, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11112, Integer.valueOf(iHashCode11112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11112, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier111111 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier111111;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance111.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit11112 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier111112 = companion;
                        boolean z1113 = z8;
                        modifier8 = modifier7;
                        float f1111111119 = fM9424constructorimpl;
                        float f11111111110 = fM9424constructorimpl2;
                        float f11111111111 = f9;
                        long j115 = jM6624getWhite0d7_KjU;
                        float f11111111112 = f10;
                        int i311118 = i32;
                        PaddingValues paddingValues115 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally112 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion11114 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally112, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11114);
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
                        Composer composerM5689constructorimpl11113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11113, measurePolicyColumnMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11113, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11113, Integer.valueOf(iHashCode11113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11113, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance112 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111112, null, null, 0, 0.0f, null, null, z1113, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier111112;
                        z10 = z1113;
                        int i311119 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f11111111110;
                        f12 = f11111111111;
                        f13 = f11111111112;
                        i34 = i311118;
                        f14 = f1111111119;
                        j3 = j115;
                        paddingValues3 = paddingValues115;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i311119, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit11113 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion11115 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11115);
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
                        Composer composerM5689constructorimpl11114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11114, measurePolicyMaybeCachedBoxMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11114, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11114, Integer.valueOf(iHashCode11114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11114, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier111113 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier111113;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance112.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit11114 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            i20 = i4 & 512;
            if (i20 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i21 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier111114 = companion;
                        boolean z1114 = z8;
                        modifier8 = modifier7;
                        float f11111111113 = fM9424constructorimpl;
                        float f11111111114 = fM9424constructorimpl2;
                        float f11111111115 = f9;
                        long j116 = jM6624getWhite0d7_KjU;
                        float f11111111116 = f10;
                        int i3111110 = i32;
                        PaddingValues paddingValues116 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally113 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion11116 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy113 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally113, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11116);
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
                        Composer composerM5689constructorimpl11115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11115, measurePolicyColumnMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11115, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11115, Integer.valueOf(iHashCode11115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11115, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance113 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111114, null, null, 0, 0.0f, null, null, z1114, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier111114;
                        z10 = z1114;
                        int i3111111 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f11111111114;
                        f12 = f11111111115;
                        f13 = f11111111116;
                        i34 = i3111110;
                        f14 = f11111111113;
                        j3 = j116;
                        paddingValues3 = paddingValues116;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111111, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit11115 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion11117 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11117);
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
                        Composer composerM5689constructorimpl11116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11116, measurePolicyMaybeCachedBoxMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11116, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11116, Integer.valueOf(iHashCode11116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11116, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier111115 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111115, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier111115;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance113.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit11116 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                i29 = i27 | 384;
            } else if ((i3 & 384) == 0) {
                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
            } else {
                i29 = i27;
            }
            if ((i3 & 3072) == 0) {
                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
            }
            i30 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i35 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                } else {
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i12 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier4;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i18 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i20 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i22 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i25 != 0) {
                    i32 = 300;
                } else {
                    i32 = i;
                }
                if (i28 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                }
                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                if (i33 != 1) {
                    Modifier modifier111116 = companion;
                    boolean z1115 = z8;
                    modifier8 = modifier7;
                    float f11111111117 = fM9424constructorimpl;
                    float f11111111118 = fM9424constructorimpl2;
                    float f11111111119 = f9;
                    long j117 = jM6624getWhite0d7_KjU;
                    float f111111111110 = f10;
                    int i3111112 = i32;
                    PaddingValues paddingValues117 = paddingValuesM2037PaddingValues0680j_4;
                    composerStartRestartGroup.startReplaceGroup(237637916);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                    Alignment.Horizontal centerHorizontally114 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion11118 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy114 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally114, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11118);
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
                    Composer composerM5689constructorimpl11117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11117, measurePolicyColumnMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11117, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11117, Integer.valueOf(iHashCode11117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11117, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance114 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111116, null, null, 0, 0.0f, null, null, z1115, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier111116;
                    z10 = z1115;
                    int i3111113 = (i5 >> 15) & 14;
                    z11 = z9;
                    f11 = f11111111118;
                    f12 = f11111111119;
                    f13 = f111111111110;
                    i34 = i3111112;
                    f14 = f11111111117;
                    j3 = j117;
                    paddingValues3 = paddingValues117;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111113, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit11117 = Unit.INSTANCE;
                } else {
                    if (i33 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(238126166);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion11119 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11119);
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
                    Composer composerM5689constructorimpl11118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11118, measurePolicyMaybeCachedBoxMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11118, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11118, Integer.valueOf(iHashCode11118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11118, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                    Modifier modifier111117 = companion;
                    modifier8 = modifier7;
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111117, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier111117;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i34 = i32;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance114.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit11118 = Unit.INSTANCE;
                    z11 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f11;
                modifier5 = modifier9;
                paddingValues2 = paddingValues3;
                j2 = j3;
                f6 = f12;
                f8 = f13;
                i31 = i34;
                f7 = f14;
                z6 = z10;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                modifier6 = modifier8;
                z7 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                f5 = f2;
                f6 = f3;
                i31 = i;
                z6 = z3;
                z7 = z4;
                modifier5 = modifier3;
                modifier6 = modifier4;
                f7 = f;
                j2 = j;
                f8 = f4;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i2 & 3072) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (cCCHorizontalPagerIndicatorPlacement == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier4 = modifier2;
            } else {
                modifier4 = modifier2;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i21 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) != 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        i29 = i27 | 384;
                    } else if ((i3 & 384) == 0) {
                        i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                    } else {
                        i29 = i27;
                    }
                    if ((i3 & 3072) == 0) {
                        i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                    }
                    i30 = i29;
                    if ((i5 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                        if (i35 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier3;
                        }
                        if (i6 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        } else {
                            cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                        }
                        if (i12 != 0) {
                            modifier7 = Modifier.INSTANCE;
                        } else {
                            modifier7 = modifier4;
                        }
                        if (i14 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl = f;
                        }
                        if (i16 != 0) {
                            fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                        } else {
                            fM9424constructorimpl2 = f2;
                        }
                        if (i18 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j;
                        }
                        if (i20 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f3;
                        }
                        if (i22 != 0) {
                            f10 = 0.4f;
                        } else {
                            f10 = f4;
                        }
                        if (i25 != 0) {
                            i32 = 300;
                        } else {
                            i32 = i;
                        }
                        if (i28 != 0) {
                            paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                        } else {
                            paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                        }
                        i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                        if (i33 != 1) {
                            Modifier modifier111118 = companion;
                            boolean z1116 = z8;
                            modifier8 = modifier7;
                            float f111111111111 = fM9424constructorimpl;
                            float f111111111112 = fM9424constructorimpl2;
                            float f111111111113 = f9;
                            long j118 = jM6624getWhite0d7_KjU;
                            float f111111111114 = f10;
                            int i3111114 = i32;
                            PaddingValues paddingValues118 = paddingValuesM2037PaddingValues0680j_4;
                            composerStartRestartGroup.startReplaceGroup(237637916);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                            Alignment.Horizontal centerHorizontally115 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion111110 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy115 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally115, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111110);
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
                            Composer composerM5689constructorimpl11119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11119, measurePolicyColumnMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11119, currentCompositionLocalMap11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11119, Integer.valueOf(iHashCode11119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11119, modifierMaterializeModifier11119, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance115 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111118, null, null, 0, 0.0f, null, null, z1116, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier111118;
                            z10 = z1116;
                            int i3111115 = (i5 >> 15) & 14;
                            z11 = z9;
                            f11 = f111111111112;
                            f12 = f111111111113;
                            f13 = f111111111114;
                            i34 = i3111114;
                            f14 = f111111111111;
                            j3 = j118;
                            paddingValues3 = paddingValues118;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111115, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit11119 = Unit.INSTANCE;
                        } else {
                            if (i33 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-1239262412);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(238126166);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion111111 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111111);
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
                            Composer composerM5689constructorimpl111110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl111110, measurePolicyMaybeCachedBoxMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111110, currentCompositionLocalMap111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111110, Integer.valueOf(iHashCode111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111110, modifierMaterializeModifier111110, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                            Modifier modifier111119 = companion;
                            modifier8 = modifier7;
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier111119, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                            modifier9 = modifier111119;
                            z10 = z8;
                            f14 = fM9424constructorimpl;
                            f11 = fM9424constructorimpl2;
                            j3 = jM6624getWhite0d7_KjU;
                            f12 = f9;
                            f13 = f10;
                            i34 = i32;
                            paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                            CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance115.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit111110 = Unit.INSTANCE;
                            z11 = z9;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        modifier5 = modifier9;
                        paddingValues2 = paddingValues3;
                        j2 = j3;
                        f6 = f12;
                        f8 = f13;
                        i31 = i34;
                        f7 = f14;
                        z6 = z10;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                        modifier6 = modifier8;
                        z7 = z11;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                        f5 = f2;
                        f6 = f3;
                        i31 = i;
                        z6 = z3;
                        z7 = z4;
                        modifier5 = modifier3;
                        modifier6 = modifier4;
                        f7 = f;
                        j2 = j;
                        f8 = f4;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 805306368;
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1111110 = companion;
                        boolean z1117 = z8;
                        modifier8 = modifier7;
                        float f111111111115 = fM9424constructorimpl;
                        float f111111111116 = fM9424constructorimpl2;
                        float f111111111117 = f9;
                        long j119 = jM6624getWhite0d7_KjU;
                        float f111111111118 = f10;
                        int i3111116 = i32;
                        PaddingValues paddingValues119 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally116 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion111112 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy116 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally116, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111112);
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
                        Composer composerM5689constructorimpl111111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111111, measurePolicyColumnMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111111, currentCompositionLocalMap111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111111, Integer.valueOf(iHashCode111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111111, modifierMaterializeModifier111111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance116 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111110, null, null, 0, 0.0f, null, null, z1117, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111110;
                        z10 = z1117;
                        int i3111117 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f111111111116;
                        f12 = f111111111117;
                        f13 = f111111111118;
                        i34 = i3111116;
                        f14 = f111111111115;
                        j3 = j119;
                        paddingValues3 = paddingValues119;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111117, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111111 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion111113 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111113);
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
                        Composer composerM5689constructorimpl111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111112, measurePolicyMaybeCachedBoxMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111112, currentCompositionLocalMap111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111112, Integer.valueOf(iHashCode111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111112, modifierMaterializeModifier111112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1111111 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111111;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance116.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111112 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            i20 = i4 & 512;
            if (i20 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i21 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1111112 = companion;
                        boolean z1118 = z8;
                        modifier8 = modifier7;
                        float f111111111119 = fM9424constructorimpl;
                        float f1111111111110 = fM9424constructorimpl2;
                        float f1111111111111 = f9;
                        long j1110 = jM6624getWhite0d7_KjU;
                        float f1111111111112 = f10;
                        int i3111118 = i32;
                        PaddingValues paddingValues1110 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally117 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion111114 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy117 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally117, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111114);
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
                        Composer composerM5689constructorimpl111113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111113, measurePolicyColumnMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111113, currentCompositionLocalMap111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111113, Integer.valueOf(iHashCode111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111113, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance117 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111112, null, null, 0, 0.0f, null, null, z1118, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111112;
                        z10 = z1118;
                        int i3111119 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f1111111111110;
                        f12 = f1111111111111;
                        f13 = f1111111111112;
                        i34 = i3111118;
                        f14 = f111111111119;
                        j3 = j1110;
                        paddingValues3 = paddingValues1110;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i3111119, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111113 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion111115 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111115);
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
                        Composer composerM5689constructorimpl111114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111114, measurePolicyMaybeCachedBoxMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111114, currentCompositionLocalMap111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111114, Integer.valueOf(iHashCode111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111114, modifierMaterializeModifier111114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1111113 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111113;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance117.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111114 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                i29 = i27 | 384;
            } else if ((i3 & 384) == 0) {
                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
            } else {
                i29 = i27;
            }
            if ((i3 & 3072) == 0) {
                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
            }
            i30 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i35 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                } else {
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i12 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier4;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i18 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i20 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i22 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i25 != 0) {
                    i32 = 300;
                } else {
                    i32 = i;
                }
                if (i28 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                }
                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                if (i33 != 1) {
                    Modifier modifier1111114 = companion;
                    boolean z1119 = z8;
                    modifier8 = modifier7;
                    float f1111111111113 = fM9424constructorimpl;
                    float f1111111111114 = fM9424constructorimpl2;
                    float f1111111111115 = f9;
                    long j1111 = jM6624getWhite0d7_KjU;
                    float f1111111111116 = f10;
                    int i31111110 = i32;
                    PaddingValues paddingValues1111 = paddingValuesM2037PaddingValues0680j_4;
                    composerStartRestartGroup.startReplaceGroup(237637916);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                    Alignment.Horizontal centerHorizontally118 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion111116 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy118 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally118, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111116);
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
                    Composer composerM5689constructorimpl111115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111115, measurePolicyColumnMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111115, currentCompositionLocalMap111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111115, Integer.valueOf(iHashCode111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111115, modifierMaterializeModifier111115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance118 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111114, null, null, 0, 0.0f, null, null, z1119, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier1111114;
                    z10 = z1119;
                    int i31111111 = (i5 >> 15) & 14;
                    z11 = z9;
                    f11 = f1111111111114;
                    f12 = f1111111111115;
                    f13 = f1111111111116;
                    i34 = i31111110;
                    f14 = f1111111111113;
                    j3 = j1111;
                    paddingValues3 = paddingValues1111;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111111, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit111115 = Unit.INSTANCE;
                } else {
                    if (i33 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(238126166);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion111117 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111117);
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
                    Composer composerM5689constructorimpl111116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111116, measurePolicyMaybeCachedBoxMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111116, currentCompositionLocalMap111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111116, Integer.valueOf(iHashCode111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111116, modifierMaterializeModifier111116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                    Modifier modifier1111115 = companion;
                    modifier8 = modifier7;
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111115, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier1111115;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i34 = i32;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance118.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit111116 = Unit.INSTANCE;
                    z11 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f11;
                modifier5 = modifier9;
                paddingValues2 = paddingValues3;
                j2 = j3;
                f6 = f12;
                f8 = f13;
                i31 = i34;
                f7 = f14;
                z6 = z10;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                modifier6 = modifier8;
                z7 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                f5 = f2;
                f6 = f3;
                i31 = i;
                z6 = z3;
                z7 = z4;
                modifier5 = modifier3;
                modifier6 = modifier4;
                f7 = f;
                j2 = j;
                f8 = f4;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z2;
        i10 = i4 & 16;
        if (i10 != 0) {
            i5 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (cCCHorizontalPagerIndicatorPlacement == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i5 |= i11;
        }
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier4 = modifier2;
        } else {
            modifier4 = modifier2;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(modifier4)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
        }
        i14 = i4 & 64;
        if (i14 != 0) {
            i5 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i5 |= i15;
        }
        i16 = i4 & 128;
        if (i16 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(f2)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i5 |= i17;
        }
        i18 = i4 & 256;
        if (i18 != 0) {
            if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i19 = 67108864;
                } else {
                    i19 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i5 |= i19;
            }
            i20 = i4 & 512;
            if (i20 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i21 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    i29 = i27 | 384;
                } else if ((i3 & 384) == 0) {
                    i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
                } else {
                    i29 = i27;
                }
                if ((i3 & 3072) == 0) {
                    i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
                }
                i30 = i29;
                if ((i5 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i35 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    } else {
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i12 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier4;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i18 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i20 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i22 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i25 != 0) {
                        i32 = 300;
                    } else {
                        i32 = i;
                    }
                    if (i28 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                    }
                    i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                    if (i33 != 1) {
                        Modifier modifier1111116 = companion;
                        boolean z11110 = z8;
                        modifier8 = modifier7;
                        float f1111111111117 = fM9424constructorimpl;
                        float f1111111111118 = fM9424constructorimpl2;
                        float f1111111111119 = f9;
                        long j1112 = jM6624getWhite0d7_KjU;
                        float f11111111111110 = f10;
                        int i31111112 = i32;
                        PaddingValues paddingValues1112 = paddingValuesM2037PaddingValues0680j_4;
                        composerStartRestartGroup.startReplaceGroup(237637916);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                        Alignment.Horizontal centerHorizontally119 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion111118 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy119 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally119, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111118);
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
                        Composer composerM5689constructorimpl111117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111117, measurePolicyColumnMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111117, currentCompositionLocalMap111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111117, Integer.valueOf(iHashCode111117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111117, modifierMaterializeModifier111117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance119 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111116, null, null, 0, 0.0f, null, null, z11110, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111116;
                        z10 = z11110;
                        int i31111113 = (i5 >> 15) & 14;
                        z11 = z9;
                        f11 = f1111111111118;
                        f12 = f1111111111119;
                        f13 = f11111111111110;
                        i34 = i31111112;
                        f14 = f1111111111117;
                        j3 = j1112;
                        paddingValues3 = paddingValues1112;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111113, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111117 = Unit.INSTANCE;
                    } else {
                        if (i33 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-1239262412);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(238126166);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion111119 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111119);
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
                        Composer composerM5689constructorimpl111118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111118, measurePolicyMaybeCachedBoxMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111118, currentCompositionLocalMap111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111118, Integer.valueOf(iHashCode111118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111118, modifierMaterializeModifier111118, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                        Modifier modifier1111117 = companion;
                        modifier8 = modifier7;
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111117, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                        modifier9 = modifier1111117;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i34 = i32;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance119.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit111118 = Unit.INSTANCE;
                        z11 = z9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f11;
                    modifier5 = modifier9;
                    paddingValues2 = paddingValues3;
                    j2 = j3;
                    f6 = f12;
                    f8 = f13;
                    i31 = i34;
                    f7 = f14;
                    z6 = z10;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                    modifier6 = modifier8;
                    z7 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                    f5 = f2;
                    f6 = f3;
                    i31 = i;
                    z6 = z3;
                    z7 = z4;
                    modifier5 = modifier3;
                    modifier6 = modifier4;
                    f7 = f;
                    j2 = j;
                    f8 = f4;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 805306368;
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                i29 = i27 | 384;
            } else if ((i3 & 384) == 0) {
                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
            } else {
                i29 = i27;
            }
            if ((i3 & 3072) == 0) {
                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
            }
            i30 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i35 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                } else {
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i12 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier4;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i18 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i20 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i22 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i25 != 0) {
                    i32 = 300;
                } else {
                    i32 = i;
                }
                if (i28 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                }
                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                if (i33 != 1) {
                    Modifier modifier1111118 = companion;
                    boolean z11111 = z8;
                    modifier8 = modifier7;
                    float f11111111111111 = fM9424constructorimpl;
                    float f11111111111112 = fM9424constructorimpl2;
                    float f11111111111113 = f9;
                    long j1113 = jM6624getWhite0d7_KjU;
                    float f11111111111114 = f10;
                    int i31111114 = i32;
                    PaddingValues paddingValues1113 = paddingValuesM2037PaddingValues0680j_4;
                    composerStartRestartGroup.startReplaceGroup(237637916);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                    Alignment.Horizontal centerHorizontally1110 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion1111110 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy1110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally1110, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111110);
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
                    Composer composerM5689constructorimpl111119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111119, measurePolicyColumnMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111119, currentCompositionLocalMap111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111119, Integer.valueOf(iHashCode111119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111119, modifierMaterializeModifier111119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1110 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111118, null, null, 0, 0.0f, null, null, z11111, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier1111118;
                    z10 = z11111;
                    int i31111115 = (i5 >> 15) & 14;
                    z11 = z9;
                    f11 = f11111111111112;
                    f12 = f11111111111113;
                    f13 = f11111111111114;
                    i34 = i31111114;
                    f14 = f11111111111111;
                    j3 = j1113;
                    paddingValues3 = paddingValues1113;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111115, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit111119 = Unit.INSTANCE;
                } else {
                    if (i33 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(238126166);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion1111111 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111111);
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
                    Composer composerM5689constructorimpl1111110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111110, measurePolicyMaybeCachedBoxMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111110, currentCompositionLocalMap1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111110, Integer.valueOf(iHashCode1111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111110, modifierMaterializeModifier1111110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                    Modifier modifier1111119 = companion;
                    modifier8 = modifier7;
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier1111119, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier1111119;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i34 = i32;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance1110.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1111110 = Unit.INSTANCE;
                    z11 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f11;
                modifier5 = modifier9;
                paddingValues2 = paddingValues3;
                j2 = j3;
                f6 = f12;
                f8 = f13;
                i31 = i34;
                f7 = f14;
                z6 = z10;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                modifier6 = modifier8;
                z7 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                f5 = f2;
                f6 = f3;
                i31 = i;
                z6 = z3;
                z7 = z4;
                modifier5 = modifier3;
                modifier6 = modifier4;
                f7 = f;
                j2 = j;
                f8 = f4;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 100663296;
        i20 = i4 & 512;
        if (i20 != 0) {
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changed(f3)) {
                    i21 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i21 = 268435456;
                }
                i5 |= i21;
            }
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                i29 = i27 | 384;
            } else if ((i3 & 384) == 0) {
                i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
            } else {
                i29 = i27;
            }
            if ((i3 & 3072) == 0) {
                i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
            }
            i30 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i35 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                } else {
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i12 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier4;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i18 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i20 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i22 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i25 != 0) {
                    i32 = 300;
                } else {
                    i32 = i;
                }
                if (i28 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
                }
                i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
                if (i33 != 1) {
                    Modifier modifier11111110 = companion;
                    boolean z11112 = z8;
                    modifier8 = modifier7;
                    float f11111111111115 = fM9424constructorimpl;
                    float f11111111111116 = fM9424constructorimpl2;
                    float f11111111111117 = f9;
                    long j1114 = jM6624getWhite0d7_KjU;
                    float f11111111111118 = f10;
                    int i31111116 = i32;
                    PaddingValues paddingValues1114 = paddingValuesM2037PaddingValues0680j_4;
                    composerStartRestartGroup.startReplaceGroup(237637916);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                    Alignment.Horizontal centerHorizontally1111 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion1111112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy1111 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally1111, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111112);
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
                    Composer composerM5689constructorimpl1111111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111111, measurePolicyColumnMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111, currentCompositionLocalMap1111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111111, Integer.valueOf(iHashCode1111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111, modifierMaterializeModifier1111111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1111 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11111110, null, null, 0, 0.0f, null, null, z11112, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier11111110;
                    z10 = z11112;
                    int i31111117 = (i5 >> 15) & 14;
                    z11 = z9;
                    f11 = f11111111111116;
                    f12 = f11111111111117;
                    f13 = f11111111111118;
                    i34 = i31111116;
                    f14 = f11111111111115;
                    j3 = j1114;
                    paddingValues3 = paddingValues1114;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111117, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1111111 = Unit.INSTANCE;
                } else {
                    if (i33 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-1239262412);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(238126166);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion1111113 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111113);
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
                    Composer composerM5689constructorimpl1111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111112, measurePolicyMaybeCachedBoxMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111112, currentCompositionLocalMap1111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111112, Integer.valueOf(iHashCode1111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111112, modifierMaterializeModifier1111112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                    Modifier modifier11111111 = companion;
                    modifier8 = modifier7;
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11111111, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                    modifier9 = modifier11111111;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i34 = i32;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance1111.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1111112 = Unit.INSTANCE;
                    z11 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f11;
                modifier5 = modifier9;
                paddingValues2 = paddingValues3;
                j2 = j3;
                f6 = f12;
                f8 = f13;
                i31 = i34;
                f7 = f14;
                z6 = z10;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
                modifier6 = modifier8;
                z7 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                f5 = f2;
                f6 = f3;
                i31 = i;
                z6 = z3;
                z7 = z4;
                modifier5 = modifier3;
                modifier6 = modifier4;
                f7 = f;
                j2 = j;
                f8 = f4;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 805306368;
        i22 = i4 & 1024;
        if (i22 != 0) {
            i23 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changed(f4)) {
                i24 = 4;
            } else {
                i24 = 2;
            }
            i23 = i3 | i24;
        } else {
            i23 = i3;
        }
        i25 = i4 & 2048;
        if (i25 != 0) {
            i23 |= 48;
        } else if ((i3 & 48) != 0) {
            if (composerStartRestartGroup.changed(i)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i23 |= i26;
        }
        i27 = i23;
        i28 = i4 & 4096;
        if (i28 != 0) {
            i29 = i27 | 384;
        } else if ((i3 & 384) == 0) {
            i29 = i27 | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
        } else {
            i29 = i27;
        }
        if ((i3 & 3072) == 0) {
            i29 |= composerStartRestartGroup.changedInstance(pageContent) ? 2048 : 1024;
        }
        i30 = i29;
        if ((i5 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
            if (i35 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier3;
            }
            if (i6 != 0) {
                z8 = true;
            } else {
                z8 = z3;
            }
            if (i8 != 0) {
                z9 = true;
            } else {
                z9 = z4;
            }
            if (i10 != 0) {
                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
            } else {
                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
            }
            if (i12 != 0) {
                modifier7 = Modifier.INSTANCE;
            } else {
                modifier7 = modifier4;
            }
            if (i14 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
            } else {
                fM9424constructorimpl = f;
            }
            if (i16 != 0) {
                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
            } else {
                fM9424constructorimpl2 = f2;
            }
            if (i18 != 0) {
                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            } else {
                jM6624getWhite0d7_KjU = j;
            }
            if (i20 != 0) {
                f9 = 1.0f;
            } else {
                f9 = f3;
            }
            if (i22 != 0) {
                f10 = 0.4f;
            } else {
                f10 = f4;
            }
            if (i25 != 0) {
                i32 = 300;
            } else {
                i32 = i;
            }
            if (i28 != 0) {
                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
            } else {
                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616585601, i5, i30, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager (CCCHorizontalPager.kt:60)");
            }
            i33 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement3.ordinal()];
            if (i33 != 1) {
                Modifier modifier11111112 = companion;
                boolean z11113 = z8;
                modifier8 = modifier7;
                float f11111111111119 = fM9424constructorimpl;
                float f111111111111110 = fM9424constructorimpl2;
                float f111111111111111 = f9;
                long j1115 = jM6624getWhite0d7_KjU;
                float f111111111111112 = f10;
                int i31111118 = i32;
                PaddingValues paddingValues1115 = paddingValuesM2037PaddingValues0680j_4;
                composerStartRestartGroup.startReplaceGroup(237637916);
                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6165L397");
                Alignment.Horizontal centerHorizontally1112 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion1111114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy1112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally1112, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111114);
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
                Composer composerM5689constructorimpl1111113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1111113, measurePolicyColumnMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1111113, currentCompositionLocalMap1111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1111113, Integer.valueOf(iHashCode1111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1111113, modifierMaterializeModifier1111113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1112 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914111714, "C142@6417L65,138@6242L240,146@6500L48:CCCHorizontalPager.kt#odpykx");
                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11111112, null, null, 0, 0.0f, null, null, z11113, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1182664626, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$1$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                modifier9 = modifier11111112;
                z10 = z11113;
                int i31111119 = (i5 >> 15) & 14;
                z11 = z9;
                f11 = f111111111111110;
                f12 = f111111111111111;
                f13 = f111111111111112;
                i34 = i31111118;
                f14 = f11111111111119;
                j3 = j1115;
                paddingValues3 = paddingValues1115;
                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z11, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, modifier8, composerStartRestartGroup, i31111119, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                Unit unit1111113 = Unit.INSTANCE;
            } else {
                if (i33 == 2) {
                    composerStartRestartGroup.startReplaceGroup(-1239262412);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(238126166);
                ComposerKt.sourceInformation(composerStartRestartGroup, "151@6656L435");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier.Companion companion1111115 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111115);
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
                Composer composerM5689constructorimpl1111114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1111114, measurePolicyMaybeCachedBoxMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1111114, currentCompositionLocalMap1111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1111114, Integer.valueOf(iHashCode1111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1111114, modifierMaterializeModifier1111114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1112 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -634646246, "C156@6853L65,152@6678L240,160@6936L141:CCCHorizontalPager.kt#odpykx");
                Modifier modifier11111113 = companion;
                modifier8 = modifier7;
                PagerKt.m2298HorizontalPager8jOkeI(pagerState, modifier11111113, null, null, 0, 0.0f, null, null, z8, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(227651353, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$2$0(pageContent, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 126) | ((i5 << 18) & 234881024), 24576, 16124);
                modifier9 = modifier11111113;
                z10 = z8;
                f14 = fM9424constructorimpl;
                f11 = fM9424constructorimpl2;
                j3 = jM6624getWhite0d7_KjU;
                f12 = f9;
                f13 = f10;
                i34 = i32;
                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                CCCHorizontalPager_yxae9cw$PageIndexIndicator(z9, pagerState, f11, f12, f13, i34, f14, j3, paddingValues3, boxScopeInstance1112.align(modifier8, Alignment.INSTANCE.getBottomCenter()), composerStartRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                Unit unit1111114 = Unit.INSTANCE;
                z11 = z9;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f5 = f11;
            modifier5 = modifier9;
            paddingValues2 = paddingValues3;
            j2 = j3;
            f6 = f12;
            f8 = f13;
            i31 = i34;
            f7 = f14;
            z6 = z10;
            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement3;
            modifier6 = modifier8;
            z7 = z11;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
            f5 = f2;
            f6 = f3;
            i31 = i;
            z6 = z3;
            z7 = z4;
            modifier5 = modifier3;
            modifier6 = modifier4;
            f7 = f;
            j2 = j;
            f8 = f4;
            paddingValues2 = paddingValues;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$lambda$3(pagerState, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier6, f7, f5, j2, f6, f8, i31, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void CCCHorizontalPager_yxae9cw$PageIndexIndicator(boolean z, final PagerState pagerState, final float f, final float f2, final float f3, final int i, final float f4, final long j, final PaddingValues paddingValues, Modifier modifier, Composer composer, int i2, int i3) {
        composer.startReplaceGroup(1510364712);
        ComposerKt.sourceInformation(composer, "C(PageIndexIndicator)N(modifier)67@2757L3295,67@2717L3335:CCCHorizontalPager.kt#odpykx");
        Modifier.Companion companion = (i3 & 1) != 0 ? Modifier.INSTANCE : modifier;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1510364712, i2, -1, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager.PageIndexIndicator (CCCHorizontalPager.kt:62)");
        }
        if (!z || pagerState.getPageCount() <= 1) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
        } else {
            BoxWithConstraintsKt.BoxWithConstraints(companion, null, false, ComposableLambdaKt.rememberComposableLambda(82810238, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0(pagerState, f, f2, f3, i, f4, j, paddingValues, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, (i2 & 14) | 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
        }
    }

    static final Unit CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0(final PagerState pagerState, float f, final float f2, final float f3, final int i, final float f4, final long j, PaddingValues paddingValues, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C68@2796L23,69@2853L24,70@2914L51,71@3005L7,87@3956L601,87@3929L628,108@4952L1090,102@4571L1471:CCCHorizontalPager.kt#odpykx");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82810238, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager.PageIndexIndicator.<anonymous> (CCCHorizontalPager.kt:68)");
            }
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2023734831, "CC(remember):CCCHorizontalPager.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(pagerState.getCurrentPage()), null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) objConsume;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            int iM9377getMaxWidthimpl = Constraints.m9377getMaxWidthimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk());
            int iMo1625roundToPx0680j_4 = density.mo1625roundToPx0680j_4(f4);
            int pageCount = (pagerState.getPageCount() * iMo1625roundToPx0680j_4) + (RangesKt.coerceAtLeast(pagerState.getPageCount() - 1, 0) * density.mo1625roundToPx0680j_4(f));
            int iMax = Math.max(density.mo1625roundToPx0680j_4(paddingValues.mo1994calculateLeftPaddingu2uoSUM(layoutDirection)), density.mo1625roundToPx0680j_4(paddingValues.mo1995calculateRightPaddingu2uoSUM(layoutDirection)));
            if (iM9377getMaxWidthimpl > 0) {
                iMax = Math.max((iM9377getMaxWidthimpl - pageCount) / 2, iMax);
            }
            int i4 = iMax;
            ComposerKt.sourceInformationMarkerStart(composer, -2023700937, "CC(remember):CCCHorizontalPager.kt#9igjgp");
            boolean zChanged = composer.changed(pagerState) | composer.changed(iM9377getMaxWidthimpl) | composer.changed(iMo1625roundToPx0680j_4) | composer.changed(lazyListStateRememberLazyListState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = (Function2) new CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1(pagerState, iM9377getMaxWidthimpl, iMo1625roundToPx0680j_4, lazyListStateRememberLazyListState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(pagerState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM2039PaddingValuesYgX7TsA$default = PaddingKt.m2039PaddingValuesYgX7TsA$default(density.mo1628toDpu2uoSUM(i4), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(f);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, -2023668576, "CC(remember):CCCHorizontalPager.kt#9igjgp");
            boolean zChanged2 = composer.changed(pagerState) | composer.changed(f2) | composer.changed(f3) | composer.changed(i) | composer.changed(f4) | composer.changed(j) | composer.changedInstance(coroutineScope);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0(pagerState, f2, f3, i, f4, j, coroutineScope, mutableState, (LazyListScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue4 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListStateRememberLazyListState, paddingValuesM2039PaddingValuesYgX7TsA$default, false, horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, null, false, null, (Function1) objRememberedValue4, composer, 196614, 456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final int CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$1(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$2(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0(final PagerState pagerState, final float f, final float f2, final int i, final float f3, final long j, final CoroutineScope coroutineScope, final MutableState mutableState, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.items$default(LazyRow, pagerState.getPageCount(), null, null, ComposableLambdaKt.composableLambdaInstance(805345362, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0(f, f2, i, f3, j, coroutineScope, pagerState, mutableState, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0(float f, float f2, int i, float f3, long j, final CoroutineScope coroutineScope, final PagerState pagerState, MutableState mutableState, LazyItemScope items, final int i2, Composer composer, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)111@5113L310,124@5793L195,117@5445L565:CCCHorizontalPager.kt#odpykx");
        if ((i3 & 48) == 0) {
            i4 = i3 | (composer.changed(i2) ? 32 : 16);
        } else {
            i4 = i3;
        }
        if (!composer.shouldExecute((i4 & 145) != 144, i4 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(805345362, i4, -1, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager.PageIndexIndicator.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CCCHorizontalPager.kt:110)");
            }
            Modifier modifierM1454backgroundbw27NRU = BackgroundKt.m1454backgroundbw27NRU(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, f3), Color.m6586copywmQWz5c$default(j, CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0$0(AnimateAsStateKt.animateFloatAsState(CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$1(mutableState) == i2 ? f : f2, AnimationSpecKt.tween$default(i, 0, null, 6, null), 0.0f, "CCCHorizontalPagerDotAlpha", null, composer, 3072, 20)), 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composer, 842805237, "CC(remember):CCCHorizontalPager.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changed(pagerState) | ((i4 & 112) == 32);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0$1$0(coroutineScope, pagerState, i2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxKt.Box(ClickableKt.m1490clickableoSLSa3U$default(modifierM1454backgroundbw27NRU, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0$1$0(CoroutineScope coroutineScope, PagerState pagerState, int i) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1(pagerState, i, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCHorizontalPager_yxae9cw$lambda$1$0(Function4 function4, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)143@6447L17:CCCHorizontalPager.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1182664626, i2, -1, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager.<anonymous>.<anonymous> (CCCHorizontalPager.kt:143)");
        }
        function4.invoke(HorizontalPager, Integer.valueOf(i), composer, Integer.valueOf(i2 & 126));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCHorizontalPager_yxae9cw$lambda$2$0(Function4 function4, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)157@6883L17:CCCHorizontalPager.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(227651353, i2, -1, "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPager.<anonymous>.<anonymous> (CCCHorizontalPager.kt:157)");
        }
        function4.invoke(HorizontalPager, Integer.valueOf(i), composer, Integer.valueOf(i2 & 126));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    private static final float CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$8$0$0$0(State<Float> state) {
        return state.getValue().floatValue();
    }
}
