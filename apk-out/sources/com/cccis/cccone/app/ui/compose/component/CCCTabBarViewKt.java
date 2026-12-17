package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TabKt;
import androidx.compose.material.TabPosition;
import androidx.compose.material.TabRowDefaults;
import androidx.compose.material.TabRowKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCTabBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013X\u008a\u0084\u0002"}, d2 = {"CCCTabBarView", "", "tabViewModel", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "tintColor", "Landroidx/compose/ui/graphics/Color;", "selectedTintColor", "horizontalPadding", "Landroidx/compose/ui/unit/Dp;", "onTabClick", "Lkotlin/Function1;", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;", "CCCTabBarView-_UMDTes", "(Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp", "selectedTabVM", "currentTabs", "Landroidx/compose/runtime/snapshots/SnapshotStateList;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCTabBarViewKt {
    static final Unit CCCTabBarView__UMDTes$lambda$4(CCCTabBarViewModel cCCTabBarViewModel, Modifier modifier, long j, long j2, float f, Function1 function1, int i, int i2, Composer composer, int i3) {
        m10668CCCTabBarView_UMDTes(cCCTabBarViewModel, modifier, j, j2, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:87:0x0199  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: CCCTabBarView-_UMDTes, reason: not valid java name */
    public static final void m10668CCCTabBarView_UMDTes(final CCCTabBarViewModel tabViewModel, Modifier modifier, long j, long j2, float f, final Function1<? super CCCTabViewModel, Unit> onTabClick, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        final long lightText;
        int i5;
        int i6;
        long primaryBlue;
        int i7;
        int i8;
        float f2;
        int i9;
        boolean z;
        Composer composer2;
        final Modifier modifier2;
        final long j3;
        final long j4;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        final float fM9424constructorimpl;
        int i10;
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(onTabClick, "onTabClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1605737274);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCTabBarView)N(tabViewModel,modifier,tintColor:c#ui.graphics.Color,selectedTintColor:c#ui.graphics.Color,horizontalPadding:c#ui.unit.Dp,onTabClick)45@1759L16,46@1828L16,50@1916L39,55@2127L305,64@2439L823,48@1850L1412:CCCTabBarView.kt#odpykx");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(tabViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    lightText = j;
                    if (composerStartRestartGroup.changed(lightText)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        primaryBlue = j2;
                        if (composerStartRestartGroup.changed(primaryBlue)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            f2 = f;
                            if (composerStartRestartGroup.changed(f2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changedInstance(onTabClick)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((i3 & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier2 = modifier;
                            j3 = lightText;
                            j4 = primaryBlue;
                            f3 = f2;
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i4 != 0) {
                                lightText = ColorKt.getLightText();
                            }
                            if (i6 != 0) {
                                primaryBlue = ColorKt.getPrimaryBlue();
                            }
                            if (i8 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                            } else {
                                fM9424constructorimpl = f2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                            }
                            final State stateCollectAsState = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                            Modifier modifier3 = companion;
                            final long j5 = primaryBlue;
                            composer2 = composerStartRestartGroup;
                            TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState2, onTabClick, tabViewModel, j5, lightText, stateCollectAsState, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            j4 = j5;
                            j3 = lightText;
                            f3 = fM9424constructorimpl;
                            modifier2 = modifier3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    f2 = f;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(onTabClick)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier2 = modifier;
                        j3 = lightText;
                        j4 = primaryBlue;
                        f3 = f2;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lightText = ColorKt.getLightText();
                        }
                        if (i6 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                        } else {
                            fM9424constructorimpl = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                        }
                        final State stateCollectAsState3 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                        final State stateCollectAsState4 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                        Modifier modifier4 = companion;
                        final long j6 = primaryBlue;
                        composer2 = composerStartRestartGroup;
                        TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState3).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState3, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState4, onTabClick, tabViewModel, j6, lightText, stateCollectAsState3, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j4 = j6;
                        j3 = lightText;
                        f3 = fM9424constructorimpl;
                        modifier2 = modifier4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                primaryBlue = j2;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(onTabClick)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier2 = modifier;
                        j3 = lightText;
                        j4 = primaryBlue;
                        f3 = f2;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lightText = ColorKt.getLightText();
                        }
                        if (i6 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                        } else {
                            fM9424constructorimpl = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                        }
                        final State stateCollectAsState5 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                        final State stateCollectAsState6 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                        Modifier modifier5 = companion;
                        final long j7 = primaryBlue;
                        composer2 = composerStartRestartGroup;
                        TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState5).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState5, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState6, onTabClick, tabViewModel, j7, lightText, stateCollectAsState5, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j4 = j7;
                        j3 = lightText;
                        f3 = fM9424constructorimpl;
                        modifier2 = modifier5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState7 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState8 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier6 = companion;
                    final long j8 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState7).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState7, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState8, onTabClick, tabViewModel, j8, lightText, stateCollectAsState7, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j8;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier6;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            lightText = j;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    primaryBlue = j2;
                    if (composerStartRestartGroup.changed(primaryBlue)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(onTabClick)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier2 = modifier;
                        j3 = lightText;
                        j4 = primaryBlue;
                        f3 = f2;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lightText = ColorKt.getLightText();
                        }
                        if (i6 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                        } else {
                            fM9424constructorimpl = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                        }
                        final State stateCollectAsState9 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                        final State stateCollectAsState10 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                        Modifier modifier7 = companion;
                        final long j9 = primaryBlue;
                        composer2 = composerStartRestartGroup;
                        TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState9).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState9, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState10, onTabClick, tabViewModel, j9, lightText, stateCollectAsState9, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j4 = j9;
                        j3 = lightText;
                        f3 = fM9424constructorimpl;
                        modifier2 = modifier7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState11 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState12 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier8 = companion;
                    final long j10 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState11).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState11, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState12, onTabClick, tabViewModel, j10, lightText, stateCollectAsState11, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j10;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            primaryBlue = j2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState13 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState14 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier9 = companion;
                    final long j11 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState13).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState13, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState14, onTabClick, tabViewModel, j11, lightText, stateCollectAsState13, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j11;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onTabClick)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                j3 = lightText;
                j4 = primaryBlue;
                f3 = f2;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lightText = ColorKt.getLightText();
                }
                if (i6 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                }
                if (i8 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                }
                final State stateCollectAsState15 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState16 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                Modifier modifier10 = companion;
                final long j12 = primaryBlue;
                composer2 = composerStartRestartGroup;
                TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState15).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState15, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState16, onTabClick, tabViewModel, j12, lightText, stateCollectAsState15, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j12;
                j3 = lightText;
                f3 = fM9424constructorimpl;
                modifier2 = modifier10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                lightText = j;
                if (composerStartRestartGroup.changed(lightText)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    primaryBlue = j2;
                    if (composerStartRestartGroup.changed(primaryBlue)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(onTabClick)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier2 = modifier;
                        j3 = lightText;
                        j4 = primaryBlue;
                        f3 = f2;
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lightText = ColorKt.getLightText();
                        }
                        if (i6 != 0) {
                            primaryBlue = ColorKt.getPrimaryBlue();
                        }
                        if (i8 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                        } else {
                            fM9424constructorimpl = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                        }
                        final State stateCollectAsState17 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                        final State stateCollectAsState18 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                        Modifier modifier11 = companion;
                        final long j13 = primaryBlue;
                        composer2 = composerStartRestartGroup;
                        TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState17).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState17, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState18, onTabClick, tabViewModel, j13, lightText, stateCollectAsState17, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j4 = j13;
                        j3 = lightText;
                        f3 = fM9424constructorimpl;
                        modifier2 = modifier11;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState19 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState110 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier12 = companion;
                    final long j14 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState19).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState19, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState110, onTabClick, tabViewModel, j14, lightText, stateCollectAsState19, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j14;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier12;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            primaryBlue = j2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState111 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState112 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier13 = companion;
                    final long j15 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState111).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState111, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState112, onTabClick, tabViewModel, j15, lightText, stateCollectAsState111, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j15;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onTabClick)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                j3 = lightText;
                j4 = primaryBlue;
                f3 = f2;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lightText = ColorKt.getLightText();
                }
                if (i6 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                }
                if (i8 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                }
                final State stateCollectAsState113 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState114 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                Modifier modifier14 = companion;
                final long j16 = primaryBlue;
                composer2 = composerStartRestartGroup;
                TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState113).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState113, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState114, onTabClick, tabViewModel, j16, lightText, stateCollectAsState113, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j16;
                j3 = lightText;
                f3 = fM9424constructorimpl;
                modifier2 = modifier14;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        lightText = j;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                primaryBlue = j2;
                if (composerStartRestartGroup.changed(primaryBlue)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onTabClick)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    j3 = lightText;
                    j4 = primaryBlue;
                    f3 = f2;
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lightText = ColorKt.getLightText();
                    }
                    if (i6 != 0) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    }
                    if (i8 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                    }
                    final State stateCollectAsState115 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState116 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifier15 = companion;
                    final long j17 = primaryBlue;
                    composer2 = composerStartRestartGroup;
                    TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState115).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState115, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState116, onTabClick, tabViewModel, j17, lightText, stateCollectAsState115, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j17;
                    j3 = lightText;
                    f3 = fM9424constructorimpl;
                    modifier2 = modifier15;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onTabClick)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                j3 = lightText;
                j4 = primaryBlue;
                f3 = f2;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lightText = ColorKt.getLightText();
                }
                if (i6 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                }
                if (i8 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                }
                final State stateCollectAsState117 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState118 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                Modifier modifier16 = companion;
                final long j18 = primaryBlue;
                composer2 = composerStartRestartGroup;
                TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState117).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState117, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState118, onTabClick, tabViewModel, j18, lightText, stateCollectAsState117, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j18;
                j3 = lightText;
                f3 = fM9424constructorimpl;
                modifier2 = modifier16;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        primaryBlue = j2;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onTabClick)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                j3 = lightText;
                j4 = primaryBlue;
                f3 = f2;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lightText = ColorKt.getLightText();
                }
                if (i6 != 0) {
                    primaryBlue = ColorKt.getPrimaryBlue();
                }
                if (i8 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
                }
                final State stateCollectAsState119 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState1110 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
                Modifier modifier17 = companion;
                final long j19 = primaryBlue;
                composer2 = composerStartRestartGroup;
                TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState119).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState119, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState1110, onTabClick, tabViewModel, j19, lightText, stateCollectAsState119, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12807552, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j19;
                j3 = lightText;
                f3 = fM9424constructorimpl;
                modifier2 = modifier17;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(onTabClick)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
            j3 = lightText;
            j4 = primaryBlue;
            f3 = f2;
        } else {
            if (i11 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier;
            }
            if (i4 != 0) {
                lightText = ColorKt.getLightText();
            }
            if (i6 != 0) {
                primaryBlue = ColorKt.getPrimaryBlue();
            }
            if (i8 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(11.0f);
            } else {
                fM9424constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1605737274, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView (CCCTabBarView.kt:44)");
            }
            final State stateCollectAsState1111 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentlySelectedTabFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState1112 = SnapshotStateKt.collectAsState(tabViewModel.getCurrentTabsFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifier18 = companion;
            final long j110 = primaryBlue;
            composer2 = composerStartRestartGroup;
            TabRowKt.m3209ScrollableTabRowsKfQg0A(CCCTabBarView__UMDTes$lambda$0(stateCollectAsState1111).getId(), SizeKt.m2076height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(16.0f), ComposableLambdaKt.rememberComposableLambda(-541100006, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$2(tabViewModel, stateCollectAsState1111, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2029409766, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3(stateCollectAsState1112, onTabClick, tabViewModel, j110, lightText, stateCollectAsState1111, fM9424constructorimpl, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12807552, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j4 = j110;
            j3 = lightText;
            f3 = fM9424constructorimpl;
            modifier2 = modifier18;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$4(tabViewModel, modifier2, j3, j4, f3, onTabClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CCCTabBarView__UMDTes$lambda$2(CCCTabBarViewModel cCCTabBarViewModel, State state, List tabPositions, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
        ComposerKt.sourceInformation(composer, "CN(tabPositions)56@2172L250:CCCTabBarView.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-541100006, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView.<anonymous> (CCCTabBarView.kt:56)");
        }
        TabRowDefaults.INSTANCE.m3202Indicator9IZ8Weo(TabRowDefaults.INSTANCE.tabIndicatorOffset(Modifier.INSTANCE, (TabPosition) tabPositions.get(cCCTabBarViewModel.findIndexFromTabId(CCCTabBarView__UMDTes$lambda$0(state).getId()))), Dp.m9424constructorimpl(3.0f), ColorKt.getPrimaryBlue(), composer, (TabRowDefaults.$stable << 9) | 432, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CCCTabBarView__UMDTes$lambda$3(State state, final Function1 function1, final CCCTabBarViewModel cCCTabBarViewModel, long j, long j2, State state2, final float f, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C*70@2700L40,71@2755L491,66@2505L741:CCCTabBarView.kt#odpykx");
        boolean z = true;
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2029409766, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView.<anonymous> (CCCTabBarView.kt:65)");
            }
            final int i2 = 0;
            for (CCCTabViewModel cCCTabViewModel : CCCTabBarView__UMDTes$lambda$1(state)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final CCCTabViewModel cCCTabViewModel2 = cCCTabViewModel;
                boolean z2 = CCCTabBarView__UMDTes$lambda$0(state2).getId() == i2 ? z : false;
                ComposerKt.sourceInformationMarkerStart(composer2, -1294834441, "CC(remember):CCCTabBarView.kt#9igjgp");
                boolean zChanged = composer2.changed(function1) | composer2.changedInstance(cCCTabBarViewModel) | composer2.changed(i2);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3$0$0$0(function1, cCCTabBarViewModel, i2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TabKt.m3196TabEVJuX4I(z2, (Function0) objRememberedValue, null, false, null, j, j2, ComposableLambdaKt.rememberComposableLambda(-1770348612, z, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CCCTabBarViewKt.CCCTabBarView__UMDTes$lambda$3$0$1(f, cCCTabViewModel2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 12582912, 28);
                composer2 = composer;
                i2 = i3;
                z = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCTabBarView__UMDTes$lambda$3$0$0$0(Function1 function1, CCCTabBarViewModel cCCTabBarViewModel, int i) {
        function1.invoke(cCCTabBarViewModel.getTabs().get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCTabBarView__UMDTes$lambda$3$0$1(float f, CCCTabViewModel cCCTabViewModel, ColumnScope Tab, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
        ComposerKt.sourceInformation(composer, "C72@2773L459:CCCTabBarView.kt#odpykx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1770348612, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCTabBarView.<anonymous>.<anonymous>.<anonymous> (CCCTabBarView.kt:72)");
            }
            Alignment bottomCenter = Alignment.INSTANCE.getBottomCenter();
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxHeight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1719017524, "C76@2937L277:CCCTabBarView.kt#odpykx");
            TextKt.m3238Text4IGK_g(cCCTabViewModel.getTitle(), PaddingKt.m2048paddingqDBjuR0$default(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, f, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(7.0f), 7, null), 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131060);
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

    private static final CCCTabViewModel CCCTabBarView__UMDTes$lambda$0(State<CCCTabViewModel> state) {
        return state.getValue();
    }

    private static final SnapshotStateList<CCCTabViewModel> CCCTabBarView__UMDTes$lambda$1(State<SnapshotStateList<CCCTabViewModel>> state) {
        return state.getValue();
    }
}
